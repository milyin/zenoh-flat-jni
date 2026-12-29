# JNI binding notes for SDK maintainers

The development generator writes [typed Kotlin](generated/io/zenoh/jni)
and [Rust wrappers](../src/generated_bindings.rs). This file now documents
the migration by hand. The previous generator's surface report and
`ignore` API are gone. Review [the declarations](../build.rs) and both
outputs together. The release and regeneration checks still track this file.

## Callbacks

Build the Kotlin sources and native library together. The following
signatures use positional arguments in generated order. The parameter
names in the examples describe the values for SDK authors.

- [QueryCallback](generated/io/zenoh/jni/query/QueryCallback.kt) grows from
  eight to nine parameters. The old lambda was
  `{ key, params, payload, id, schema, attachment, replies, query -> … }`.
  Use `{ key, params, payload, hasEncoding, id, schema, attachment, replies, query -> … }`.
  Pass `if (hasEncoding) id else null` and `replies.wireValue` to an adapter
  that expects the nullable ID and integer policy. A present ID can be zero.
  Keep absent, empty and binary schemas distinct.
- [ReplyCallback](generated/io/zenoh/jni/query/ReplyCallback.kt) grows from
  17 to 19 parameters. Insert `hasSample` after `isOk` and `hasError` before
  the error payload. The inactive arm's nullable fields are null.
- [SampleCallback](generated/io/zenoh/jni/sample/SampleCallback.kt) keeps
  12 parameters. Kind, priority, congestion control and reliability now
  use enums in both samples and replies. [HelloCallback](generated/io/zenoh/jni/scouting/HelloCallback.kt)
  receives `WhatAmI` in place of its first integer. Use `.wireValue` for a
  numeric SDK field and `fromWire` for the reverse conversion.
- `VoidCallback`, `boolCallback` and `MissCallback` still take zero arguments,
  a Boolean and a Miss respectively. Use typed callbacks directly. The old
  `*CallbackRaw` and `asRaw()` helpers are gone.

```text
QueryCallback.run(String, String, ZBytes?, Boolean, Int?, ByteArray?,
                  ZBytes?, ReplyKeyExpr, Query)
ReplyCallback.run(EntityGlobalId?, Boolean, Boolean, String?, ZBytes?, Int?,
                  ByteArray?, SampleKind?, Timestamp?, Boolean?, Priority?,
                  CongestionControl?, ZBytes?, Reliability?, SourceInfo?,
                  Boolean, ZBytes?, Int?, ByteArray?)
SampleCallback.run(String, ZBytes, Int, ByteArray?, SampleKind, Timestamp?,
                   Boolean, Priority, CongestionControl, ZBytes?, Reliability, SourceInfo?)
HelloCallback.run(WhatAmI, ZenohId, List<String>)
```

For optional encoding inputs, replace the previous four slots
`selector, nullableId, schema, handle` with
`present, variant, id, schema, handle`. For example, use
`true, 0, 0, null, null` for Zenoh bytes and `false, 0, 0, null, null`
for no encoding. Variant 1 borrows an existing handle.

## Ownership and exclusions

Use `use` or try-with-resources for each delivered handle. Call `take()`
inside that scope to retain a query or a buffer. Close the queued query
after replying to finish the stream. Its getter results are independent
owners. See [the ownership tests](../src/test/kotlin/io/zenoh/jni/CallbackOwnershipTest.kt).
Subscriber delivery moves the sample through `sample_into_struct`. A reply
only lends its sample, so that path uses `sample_to_struct`. Neither
callback includes the timestamp stack. Standalone sample factories return
handles with on-demand getters.

The following exclusions from the previous binding remain intentional.

- The 53 `encoding_const_*` loans only supply name and ID expressions.
- Publisher, subscriber, advanced publisher, advanced subscriber, querier
  and queryable omit `get_id`, `get_key_expr` and `undeclare`. SDKs retain
  metadata and closing a handle undeclares it. Matching and sample-miss
  listeners and liveliness tokens likewise use close.
- Session lifecycle uses handle operations. `session_close`,
  `session_is_closed` and `session_new_timestamp` remain unbound.
  Byte-array inputs use `zbytes_new_from_vec`, excluding `zbytes_new_from_slice`.
