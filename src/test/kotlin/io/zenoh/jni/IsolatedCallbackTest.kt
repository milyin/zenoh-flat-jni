package io.zenoh.jni

import io.zenoh.jni.bytes.ZBytes
import io.zenoh.jni.config.Config
import io.zenoh.jni.keyexpr.KeyExpr
import io.zenoh.jni.sample.SampleCallback
import io.zenoh.jni.sample.SampleKind
import io.zenoh.jni.session.Session
import java.io.File
import java.net.ServerSocket
import java.net.URLClassLoader
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertTrue

class IsolatedCallbackTest {
    @Test
    fun repeatedCallbacksUseIsolatedApplicationClassesOnNativeWorkers() {
        val classpath = listOf(IsolatedCallbackProbe::class.java, KeyExpr::class.java, Unit::class.java)
            .map { File(it.protectionDomain.codeSource.location.toURI()).path }
            .distinct().joinToString(File.pathSeparator)
        val java = File(System.getProperty("java.home"), "bin/java")
        val log = File.createTempFile("zenoh-isolated-callback-", ".log")
        try {
            val builder = ProcessBuilder(
                java.path, "-Xcheck:jni", "-Djava.library.path=${System.getProperty("java.library.path")}",
                "-cp", classpath,
                "io.zenoh.jni.IsolatedCallbackProbe",
            ).redirectErrorStream(true).redirectOutput(log)
            if (System.getProperty("os.name") == "Mac OS X") {
                builder.environment()["DYLD_PRINT_LIBRARIES"] = "1"
            }
            val process = builder.start()
            try {
                assertTrue(process.waitFor(45, TimeUnit.SECONDS), "isolated callback JVM timed out")
                val output = log.readText()
                output.lineSequence().filter {
                    it.contains("zenoh_flat_jni") || it.contains("isolated callback PASS")
                }.forEach(::println)
                assertTrue(process.exitValue() == 0 && output.contains("isolated callback PASS"), output)
                assertTrue(!output.contains("WARNING in native method"), output)
            } finally {
                if (process.isAlive) process.destroyForcibly()
            }
        } finally {
            log.delete()
        }
    }
}

object IsolatedCallbackProbe {
    @JvmStatic
    fun main(args: Array<String>) {
        val urls = System.getProperty("java.class.path").split(File.pathSeparator)
            .map { File(it).toURI().toURL() }.toTypedArray()
        URLClassLoader(urls, ClassLoader.getPlatformClassLoader()).use { loader ->
            val probe = loader.loadClass(IsolatedCallbackProbe::class.java.name)
            check(probe.classLoader === loader)
            probe.getMethod("exercise").invoke(null)
        }
    }

    @JvmStatic
    fun exercise() {
        val loader = IsolatedCallbackProbe::class.java.classLoader
        check(KeyExpr::class.java.classLoader === loader)
        check(ClassLoader.getSystemClassLoader().loadClass(KeyExpr::class.java.name) !== KeyExpr::class.java)
        val domainError = ErrorHandler<Nothing> { error("domain: $it") }
        KeyExpr.newTryFrom("bridge/test", onError = domainError).use { key ->
            check(key.intersects("bridge/**"))
            KeyExpr.newTryFrom("bridge/**", onError = domainError).use { filter ->
                check(key.intersects(filter) && filter.asStr() == "bridge/**")
            }
            var rejected = 0
            check(!key.intersects("bridge//test", JniErrorHandler { rejected++; false }))
            check(rejected == 1)
        }

        val port = ServerSocket(0).use { it.localPort }
        val endpoint = "tcp/127.0.0.1:$port"
        val scouting = "scouting:{multicast:{enabled:false},gossip:{enabled:false}}"
        val listener = Config.newFromJson5(
            "{mode:'peer',listen:{endpoints:['$endpoint']},$scouting}", onError = domainError,
        )
        val client = Config.newFromJson5(
            "{mode:'peer',connect:{endpoints:['$endpoint']},$scouting}", onError = domainError,
        )
        val target = "bridge/isolated-callback"
        val caller = Thread.currentThread()
        val deliveries = LinkedBlockingQueue<Result<Int>>()
        val callback = SampleCallback { key, payload, _, _, kind, _, _, _, _, attachment, _, _ ->
            deliveries.add(runCatching {
                payload.use {
                    attachment.use {
                        check(Thread.currentThread() !== caller)
                        check(key == target)
                        check(payload.javaClass === ZBytes::class.java && payload.javaClass.classLoader === loader)
                        check(kind.javaClass === SampleKind::class.java && kind === SampleKind.Put)
                        payload.toBytes().single().toInt()
                    }
                }
            })
        }
        check(callback.javaClass.classLoader === loader)
        Session.`open`(listener, onError = domainError).use { receiver ->
            Session.`open`(client, onError = domainError).use { sender ->
                receiver.declareSubscriber(target, callback, VoidCallback {}, onError = domainError).use {
                    val received = mutableSetOf<Int>()
                    val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(15)
                    for (value in 1..6) {
                        while (value !in received && System.nanoTime() < deadline) {
                            sender.put(target, byteArrayOf(value.toByte()), false, 0, 0, null, null,
                                null, null, null, null, null, onError = domainError)
                            deliveries.poll(100, TimeUnit.MILLISECONDS)?.getOrThrow()?.let(received::add)
                        }
                        check(value in received) { "missing native worker callback $value" }
                    }
                }
            }
        }
        println("isolated callback PASS: 6 messages with application class identity on native workers")
    }
}
