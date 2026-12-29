package io.zenoh.jni

/** Domain-error callback. Called after JNI and handle locks finish. Handle arguments are closed after run; call take() to retain an owner. */
public fun interface ErrorHandler<out R> { public fun run(message: String): R }
