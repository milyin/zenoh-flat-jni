package io.zenoh.jni.query

/** Close each handle member explicitly. Copies share the same handle objects. */
public data class Selector(
    public val key_expr: io.zenoh.jni.keyexpr.KeyExpr,
    public val parameters: kotlin.String
)
