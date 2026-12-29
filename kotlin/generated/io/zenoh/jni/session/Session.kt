@file:Suppress("UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION")
package io.zenoh.jni.session

public class Session internal constructor(raw: Long) : io.zenoh.jni.GcNativeHandle(raw, { io.zenoh.jni.JNINative.drop_Session_2f04eec94c8ba1e2(it) }) {
    override val handleType: Long get() = 6263961171985477299L
    public fun take(): Session = synchronized(this) { check(!isClosed) { "closed or consumed handle" }; val owner = Session(raw); markConsumed(); owner }
    override fun freeNative(raw: Long) { io.zenoh.jni.JNINative.drop_Session_2f04eec94c8ba1e2(raw) }

    public fun getZid(onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.ZenohId> = __pb_call_session_get_zid_5e8e7ffc24df3362_default_1()): io.zenoh.jni.config.ZenohId = __pb_call_session_get_zid_5e8e7ffc24df3362(this, onError)

    public fun declarePublisher(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Publisher> = __pb_call_session_declare_publisher_cc7d56fe78cd17b1_default_13(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Publisher>): io.zenoh.jni.pubsub.Publisher = __pb_call_session_declare_publisher_cc7d56fe78cd17b1(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, encodingPresent, encodingSomeVariant, encodingSomeVariant0Id, encodingSomeVariant0Schema, encodingSomeVariant1, congestionControl, priority, express, reliability, onBindingError, onError)

    public fun declarePublisher(keyExpr: String, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Publisher> = __pb_call_session_declare_publisher_cc7d56fe78cd17b1_default_13(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Publisher>): io.zenoh.jni.pubsub.Publisher = this.declarePublisher(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, encodingPresent = encodingPresent, encodingSomeVariant = encodingSomeVariant, encodingSomeVariant0Id = encodingSomeVariant0Id, encodingSomeVariant0Schema = encodingSomeVariant0Schema, encodingSomeVariant1 = encodingSomeVariant1, congestionControl = congestionControl, priority = priority, express = express, reliability = reliability, onBindingError = onBindingError, onError = onError)

    public fun declarePublisher(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Publisher> = __pb_call_session_declare_publisher_cc7d56fe78cd17b1_default_13(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Publisher>): io.zenoh.jni.pubsub.Publisher = this.declarePublisher(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, encodingPresent = encodingPresent, encodingSomeVariant = encodingSomeVariant, encodingSomeVariant0Id = encodingSomeVariant0Id, encodingSomeVariant0Schema = encodingSomeVariant0Schema, encodingSomeVariant1 = encodingSomeVariant1, congestionControl = congestionControl, priority = priority, express = express, reliability = reliability, onBindingError = onBindingError, onError = onError)

    public fun declareAdvancedPublisher(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, reliability: io.zenoh.jni.qos.Reliability?, sampleMissDetection: io.zenoh.jni.pubsub.MissDetectionConfig?, publisherDetection: Boolean?, cache: io.zenoh.jni.pubsub.CacheConfig?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedPublisher> = __pb_call_session_declare_advanced_publisher_7cf5fc484543b331_default_16(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.AdvancedPublisher>): io.zenoh.jni.pubsub.AdvancedPublisher = __pb_call_session_declare_advanced_publisher_7cf5fc484543b331(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, encodingPresent, encodingSomeVariant, encodingSomeVariant0Id, encodingSomeVariant0Schema, encodingSomeVariant1, congestionControl, priority, express, reliability, sampleMissDetection, publisherDetection, cache, onBindingError, onError)

    public fun declareAdvancedPublisher(keyExpr: String, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, reliability: io.zenoh.jni.qos.Reliability?, sampleMissDetection: io.zenoh.jni.pubsub.MissDetectionConfig?, publisherDetection: Boolean?, cache: io.zenoh.jni.pubsub.CacheConfig?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedPublisher> = __pb_call_session_declare_advanced_publisher_7cf5fc484543b331_default_16(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.AdvancedPublisher>): io.zenoh.jni.pubsub.AdvancedPublisher = this.declareAdvancedPublisher(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, encodingPresent = encodingPresent, encodingSomeVariant = encodingSomeVariant, encodingSomeVariant0Id = encodingSomeVariant0Id, encodingSomeVariant0Schema = encodingSomeVariant0Schema, encodingSomeVariant1 = encodingSomeVariant1, congestionControl = congestionControl, priority = priority, express = express, reliability = reliability, sampleMissDetection = sampleMissDetection, publisherDetection = publisherDetection, cache = cache, onBindingError = onBindingError, onError = onError)

    public fun declareAdvancedPublisher(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, reliability: io.zenoh.jni.qos.Reliability?, sampleMissDetection: io.zenoh.jni.pubsub.MissDetectionConfig?, publisherDetection: Boolean?, cache: io.zenoh.jni.pubsub.CacheConfig?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedPublisher> = __pb_call_session_declare_advanced_publisher_7cf5fc484543b331_default_16(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.AdvancedPublisher>): io.zenoh.jni.pubsub.AdvancedPublisher = this.declareAdvancedPublisher(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, encodingPresent = encodingPresent, encodingSomeVariant = encodingSomeVariant, encodingSomeVariant0Id = encodingSomeVariant0Id, encodingSomeVariant0Schema = encodingSomeVariant0Schema, encodingSomeVariant1 = encodingSomeVariant1, congestionControl = congestionControl, priority = priority, express = express, reliability = reliability, sampleMissDetection = sampleMissDetection, publisherDetection = publisherDetection, cache = cache, onBindingError = onBindingError, onError = onError)

    public fun put(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, attachment: ByteArray?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_session_put_054d6a6eed1a0074_default_15(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_session_put_054d6a6eed1a0074(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, payload, encodingPresent, encodingSomeVariant, encodingSomeVariant0Id, encodingSomeVariant0Schema, encodingSomeVariant1, congestionControl, priority, express, attachment, reliability, onBindingError, onError)

    public fun put(keyExpr: String, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, attachment: ByteArray?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_session_put_054d6a6eed1a0074_default_15(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.put(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, payload = payload, encodingPresent = encodingPresent, encodingSomeVariant = encodingSomeVariant, encodingSomeVariant0Id = encodingSomeVariant0Id, encodingSomeVariant0Schema = encodingSomeVariant0Schema, encodingSomeVariant1 = encodingSomeVariant1, congestionControl = congestionControl, priority = priority, express = express, attachment = attachment, reliability = reliability, onBindingError = onBindingError, onError = onError)

    public fun put(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, attachment: ByteArray?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_session_put_054d6a6eed1a0074_default_15(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.put(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, payload = payload, encodingPresent = encodingPresent, encodingSomeVariant = encodingSomeVariant, encodingSomeVariant0Id = encodingSomeVariant0Id, encodingSomeVariant0Schema = encodingSomeVariant0Schema, encodingSomeVariant1 = encodingSomeVariant1, congestionControl = congestionControl, priority = priority, express = express, attachment = attachment, reliability = reliability, onBindingError = onBindingError, onError = onError)

    public fun delete(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, attachment: ByteArray?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_session_delete_bca30eb876431dd3_default_9(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_session_delete_bca30eb876431dd3(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, congestionControl, priority, express, attachment, reliability, onBindingError, onError)

    public fun delete(keyExpr: String, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, attachment: ByteArray?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_session_delete_bca30eb876431dd3_default_9(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.delete(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, congestionControl = congestionControl, priority = priority, express = express, attachment = attachment, reliability = reliability, onBindingError = onBindingError, onError = onError)

    public fun delete(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, attachment: ByteArray?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_session_delete_bca30eb876431dd3_default_9(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.delete(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, congestionControl = congestionControl, priority = priority, express = express, attachment = attachment, reliability = reliability, onBindingError = onBindingError, onError = onError)

    public fun declareSubscriber(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = __pb_call_session_declare_subscriber_a8ac8870ceaf4234_default_6(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = __pb_call_session_declare_subscriber_a8ac8870ceaf4234(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, callback, onClose, onBindingError, onError)

    public fun declareSubscriber(keyExpr: String, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = __pb_call_session_declare_subscriber_a8ac8870ceaf4234_default_6(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = this.declareSubscriber(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, callback = callback, onClose = onClose, onBindingError = onBindingError, onError = onError)

    public fun declareSubscriber(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = __pb_call_session_declare_subscriber_a8ac8870ceaf4234_default_6(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = this.declareSubscriber(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, callback = callback, onClose = onClose, onBindingError = onBindingError, onError = onError)

    public fun declareAdvancedSubscriber(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, history: io.zenoh.jni.pubsub.HistoryConfig?, recovery: io.zenoh.jni.pubsub.RecoveryConfig?, queryTimeout: ULong?, subscriberDetection: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedSubscriber> = __pb_call_session_declare_advanced_subscriber_a6bb99a477ae19ac_default_10(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.AdvancedSubscriber>): io.zenoh.jni.pubsub.AdvancedSubscriber = __pb_call_session_declare_advanced_subscriber_a6bb99a477ae19ac(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, callback, onClose, history, recovery, queryTimeout, subscriberDetection, onBindingError, onError)

    public fun declareAdvancedSubscriber(keyExpr: String, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, history: io.zenoh.jni.pubsub.HistoryConfig?, recovery: io.zenoh.jni.pubsub.RecoveryConfig?, queryTimeout: ULong?, subscriberDetection: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedSubscriber> = __pb_call_session_declare_advanced_subscriber_a6bb99a477ae19ac_default_10(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.AdvancedSubscriber>): io.zenoh.jni.pubsub.AdvancedSubscriber = this.declareAdvancedSubscriber(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, callback = callback, onClose = onClose, history = history, recovery = recovery, queryTimeout = queryTimeout, subscriberDetection = subscriberDetection, onBindingError = onBindingError, onError = onError)

    public fun declareAdvancedSubscriber(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, history: io.zenoh.jni.pubsub.HistoryConfig?, recovery: io.zenoh.jni.pubsub.RecoveryConfig?, queryTimeout: ULong?, subscriberDetection: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedSubscriber> = __pb_call_session_declare_advanced_subscriber_a6bb99a477ae19ac_default_10(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.AdvancedSubscriber>): io.zenoh.jni.pubsub.AdvancedSubscriber = this.declareAdvancedSubscriber(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, callback = callback, onClose = onClose, history = history, recovery = recovery, queryTimeout = queryTimeout, subscriberDetection = subscriberDetection, onBindingError = onBindingError, onError = onError)

    public fun declareQuerier(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, target: io.zenoh.jni.query.QueryTarget?, consolidation: io.zenoh.jni.query.ConsolidationMode?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, timeoutMs: Long?, acceptReplies: io.zenoh.jni.query.ReplyKeyExpr?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Querier> = __pb_call_session_declare_querier_00c2a27d63e433b1_default_11(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.query.Querier>): io.zenoh.jni.query.Querier = __pb_call_session_declare_querier_00c2a27d63e433b1(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, target, consolidation, congestionControl, priority, express, timeoutMs, acceptReplies, onBindingError, onError)

    public fun declareQuerier(keyExpr: String, target: io.zenoh.jni.query.QueryTarget?, consolidation: io.zenoh.jni.query.ConsolidationMode?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, timeoutMs: Long?, acceptReplies: io.zenoh.jni.query.ReplyKeyExpr?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Querier> = __pb_call_session_declare_querier_00c2a27d63e433b1_default_11(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.query.Querier>): io.zenoh.jni.query.Querier = this.declareQuerier(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, target = target, consolidation = consolidation, congestionControl = congestionControl, priority = priority, express = express, timeoutMs = timeoutMs, acceptReplies = acceptReplies, onBindingError = onBindingError, onError = onError)

    public fun declareQuerier(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, target: io.zenoh.jni.query.QueryTarget?, consolidation: io.zenoh.jni.query.ConsolidationMode?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, timeoutMs: Long?, acceptReplies: io.zenoh.jni.query.ReplyKeyExpr?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Querier> = __pb_call_session_declare_querier_00c2a27d63e433b1_default_11(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.query.Querier>): io.zenoh.jni.query.Querier = this.declareQuerier(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, target = target, consolidation = consolidation, congestionControl = congestionControl, priority = priority, express = express, timeoutMs = timeoutMs, acceptReplies = acceptReplies, onBindingError = onBindingError, onError = onError)

    public fun declareQueryable(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, complete: Boolean?, callback: io.zenoh.jni.query.QueryCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Queryable> = __pb_call_session_declare_queryable_4a55c396e06f95b9_default_7(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.query.Queryable>): io.zenoh.jni.query.Queryable = __pb_call_session_declare_queryable_4a55c396e06f95b9(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, complete, callback, onClose, onBindingError, onError)

    public fun declareQueryable(keyExpr: String, complete: Boolean?, callback: io.zenoh.jni.query.QueryCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Queryable> = __pb_call_session_declare_queryable_4a55c396e06f95b9_default_7(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.query.Queryable>): io.zenoh.jni.query.Queryable = this.declareQueryable(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, complete = complete, callback = callback, onClose = onClose, onBindingError = onBindingError, onError = onError)

    public fun declareQueryable(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, complete: Boolean?, callback: io.zenoh.jni.query.QueryCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Queryable> = __pb_call_session_declare_queryable_4a55c396e06f95b9_default_7(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.query.Queryable>): io.zenoh.jni.query.Queryable = this.declareQueryable(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, complete = complete, callback = callback, onClose = onClose, onBindingError = onBindingError, onError = onError)

    public fun declareKeyexpr(keyExpr: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = __pb_call_session_declare_keyexpr_ce6d14e382b5a4eb_default_2(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = __pb_call_session_declare_keyexpr_ce6d14e382b5a4eb(this, keyExpr, onBindingError, onError)

    public fun undeclareKeyexpr(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_session_undeclare_keyexpr_9d80cab544cc09bf_default_2(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_session_undeclare_keyexpr_9d80cab544cc09bf(this, keyExpr, onBindingError, onError)

    public fun `get`(selector: io.zenoh.jni.query.Selector, timeoutMs: Long?, target: io.zenoh.jni.query.QueryTarget?, consolidation: io.zenoh.jni.query.ConsolidationMode?, acceptReplies: io.zenoh.jni.query.ReplyKeyExpr?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, payload: ByteArray?, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, attachment: ByteArray?, callback: io.zenoh.jni.query.ReplyCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_session_get_ac81bb2c4c031a4e_default_18(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_session_get_ac81bb2c4c031a4e(this, selector, timeoutMs, target, consolidation, acceptReplies, congestionControl, priority, express, payload, encodingPresent, encodingSomeVariant, encodingSomeVariant0Id, encodingSomeVariant0Schema, encodingSomeVariant1, attachment, callback, onClose, onBindingError, onError)

    public fun getPeersZid(onError: io.zenoh.jni.JniErrorHandler<kotlin.collections.List<io.zenoh.jni.config.ZenohId>> = __pb_call_session_get_peers_zid_39dc3244e560a4c3_default_1()): kotlin.collections.List<io.zenoh.jni.config.ZenohId> = __pb_call_session_get_peers_zid_39dc3244e560a4c3(this, onError)

    public fun getRoutersZid(onError: io.zenoh.jni.JniErrorHandler<kotlin.collections.List<io.zenoh.jni.config.ZenohId>> = __pb_call_session_get_routers_zid_5c45bb27ff0ef207_default_1()): kotlin.collections.List<io.zenoh.jni.config.ZenohId> = __pb_call_session_get_routers_zid_5c45bb27ff0ef207(this, onError)

    public fun livelinessDeclareToken(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.liveliness.LivelinessToken> = __pb_call_liveliness_declare_token_2dfdb2598c5b41aa_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.liveliness.LivelinessToken>): io.zenoh.jni.liveliness.LivelinessToken = __pb_call_liveliness_declare_token_2dfdb2598c5b41aa(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, onBindingError, onError)

    public fun livelinessDeclareToken(keyExpr: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.liveliness.LivelinessToken> = __pb_call_liveliness_declare_token_2dfdb2598c5b41aa_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.liveliness.LivelinessToken>): io.zenoh.jni.liveliness.LivelinessToken = this.livelinessDeclareToken(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, onBindingError = onBindingError, onError = onError)

    public fun livelinessDeclareToken(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.liveliness.LivelinessToken> = __pb_call_liveliness_declare_token_2dfdb2598c5b41aa_default_4(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.liveliness.LivelinessToken>): io.zenoh.jni.liveliness.LivelinessToken = this.livelinessDeclareToken(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, onBindingError = onBindingError, onError = onError)

    public fun livelinessGet(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, timeoutMs: Long, callback: io.zenoh.jni.query.ReplyCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_liveliness_get_1dc02f7deca9ee8b_default_7(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = __pb_call_liveliness_get_1dc02f7deca9ee8b(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, timeoutMs, callback, onClose, onBindingError, onError)

    public fun livelinessGet(keyExpr: String, timeoutMs: Long, callback: io.zenoh.jni.query.ReplyCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_liveliness_get_1dc02f7deca9ee8b_default_7(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.livelinessGet(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, timeoutMs = timeoutMs, callback = callback, onClose = onClose, onBindingError = onBindingError, onError = onError)

    public fun livelinessGet(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, timeoutMs: Long, callback: io.zenoh.jni.query.ReplyCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit> = __pb_call_liveliness_get_1dc02f7deca9ee8b_default_7(), onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = this.livelinessGet(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, timeoutMs = timeoutMs, callback = callback, onClose = onClose, onBindingError = onBindingError, onError = onError)

    public fun livelinessDeclareSubscriber(keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, history: Boolean, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = __pb_call_liveliness_declare_subscriber_8876d865ece1bf09_default_7(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = __pb_call_liveliness_declare_subscriber_8876d865ece1bf09(this, keyExprVariant, keyExprVariant0S, keyExprVariant1, history, callback, onClose, onBindingError, onError)

    public fun livelinessDeclareSubscriber(keyExpr: String, history: Boolean, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = __pb_call_liveliness_declare_subscriber_8876d865ece1bf09_default_7(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = this.livelinessDeclareSubscriber(keyExprVariant = 0, keyExprVariant0S = keyExpr, keyExprVariant1 = null, history = history, callback = callback, onClose = onClose, onBindingError = onBindingError, onError = onError)

    public fun livelinessDeclareSubscriber(keyExpr: io.zenoh.jni.keyexpr.KeyExpr, history: Boolean, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = __pb_call_liveliness_declare_subscriber_8876d865ece1bf09_default_7(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = this.livelinessDeclareSubscriber(keyExprVariant = 1, keyExprVariant0S = null, keyExprVariant1 = keyExpr, history = history, callback = callback, onClose = onClose, onBindingError = onBindingError, onError = onError)

    public companion object {
        public fun `open`(config: io.zenoh.jni.config.Config, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.session.Session> = __pb_call_open_bb48f4e21b959a65_default_1(), onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.session.Session>): io.zenoh.jni.session.Session = __pb_call_open_bb48f4e21b959a65(config, onBindingError, onError)
    }
}

private fun __pb_call_open_bb48f4e21b959a65_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.session.Session> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_open_bb48f4e21b959a65(config: io.zenoh.jni.config.Config, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.session.Session>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.session.Session>): io.zenoh.jni.session.Session = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { config } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_open_bb48f4e21b959a65(nativeArgument0, nativeArgument1, nativeArgument2) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle0?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle0?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.session.Session? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Session_2f04eec94c8ba1e2(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.session.Session? = null
        try {
            output0 = io.zenoh.jni.session.Session(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Session_2f04eec94c8ba1e2(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_session_get_zid_5e8e7ffc24df3362_default_1(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.ZenohId> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_get_zid_5e8e7ffc24df3362(session: io.zenoh.jni.session.Session, onError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.config.ZenohId>): io.zenoh.jni.config.ZenohId = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_get_zid_5e8e7ffc24df3362(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    io.zenoh.jni.config.ZenohId(nativeResult as ByteArray)
    } finally { returnCapture.release() }
}

private fun __pb_call_session_declare_publisher_cc7d56fe78cd17b1_default_13(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Publisher> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_declare_publisher_cc7d56fe78cd17b1(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Publisher>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Publisher>): io.zenoh.jni.pubsub.Publisher = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle2: io.zenoh.jni.NativeHandle? = try { if (encodingPresent) (if (true && encodingSomeVariant == 1) requireNotNull(encodingSomeVariant1) { "null handle" } else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1, __pb_handle2) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (encodingPresent) run { val value = encodingSomeVariant; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (encodingPresent) encodingSomeVariant0Id else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { if (encodingPresent) if (((true) && (encodingSomeVariant == 0)) && (encodingSomeVariant0Schema != null)) requireNotNull(requireNotNull(encodingSomeVariant0Schema)) { "invalid option payload" } else null else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { __pb_handle2?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { if (congestionControl != null) run { val value = requireNotNull(congestionControl).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { if (priority != null) run { val value = requireNotNull(priority).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { (if (express != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument11 = try { if (express != null) requireNotNull(express) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument12 = try { if (reliability != null) run { val value = requireNotNull(reliability).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument13 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument14 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_declare_publisher_cc7d56fe78cd17b1(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10, nativeArgument11, nativeArgument12, nativeArgument13, nativeArgument14) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.pubsub.Publisher? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Publisher_a65a328981a5ac82(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.pubsub.Publisher? = null
        try {
            output0 = io.zenoh.jni.pubsub.Publisher(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Publisher_a65a328981a5ac82(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_session_declare_advanced_publisher_7cf5fc484543b331_default_16(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedPublisher> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_declare_advanced_publisher_7cf5fc484543b331(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, reliability: io.zenoh.jni.qos.Reliability?, sampleMissDetection: io.zenoh.jni.pubsub.MissDetectionConfig?, publisherDetection: Boolean?, cache: io.zenoh.jni.pubsub.CacheConfig?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedPublisher>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.AdvancedPublisher>): io.zenoh.jni.pubsub.AdvancedPublisher = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle2: io.zenoh.jni.NativeHandle? = try { if (encodingPresent) (if (true && encodingSomeVariant == 1) requireNotNull(encodingSomeVariant1) { "null handle" } else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1, __pb_handle2) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (encodingPresent) run { val value = encodingSomeVariant; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (encodingPresent) encodingSomeVariant0Id else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { if (encodingPresent) if (((true) && (encodingSomeVariant == 0)) && (encodingSomeVariant0Schema != null)) requireNotNull(requireNotNull(encodingSomeVariant0Schema)) { "invalid option payload" } else null else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { __pb_handle2?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { if (congestionControl != null) run { val value = requireNotNull(congestionControl).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { if (priority != null) run { val value = requireNotNull(priority).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { (if (express != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument11 = try { if (express != null) requireNotNull(express) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument12 = try { if (reliability != null) run { val value = requireNotNull(reliability).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument13 = try { (if (sampleMissDetection != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument14 = try { if (sampleMissDetection != null) if (requireNotNull(sampleMissDetection).heartbeat != null) run { val value = requireNotNull(requireNotNull(sampleMissDetection).heartbeat).toLong(); require(value != -1L) { "invalid option payload" }; value } else -1L else 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument15 = try { if (sampleMissDetection != null) requireNotNull(sampleMissDetection).sporadic else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument16 = try { (if (publisherDetection != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument17 = try { if (publisherDetection != null) requireNotNull(publisherDetection) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument18 = try { (if (cache != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument19 = try { if (cache != null) requireNotNull(cache).max_samples.toLong() else 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument20 = try { if (cache != null) requireNotNull(cache).replies_config.priority.wireValue else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument21 = try { if (cache != null) requireNotNull(cache).replies_config.congestion_control.wireValue else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument22 = try { if (cache != null) requireNotNull(cache).replies_config.is_express else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument23 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument24 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_declare_advanced_publisher_7cf5fc484543b331(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10, nativeArgument11, nativeArgument12, nativeArgument13, nativeArgument14, nativeArgument15, nativeArgument16, nativeArgument17, nativeArgument18, nativeArgument19, nativeArgument20, nativeArgument21, nativeArgument22, nativeArgument23, nativeArgument24) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.pubsub.AdvancedPublisher? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_AdvancedPublisher_c3bbb9534a07f01e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.pubsub.AdvancedPublisher? = null
        try {
            output0 = io.zenoh.jni.pubsub.AdvancedPublisher(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_AdvancedPublisher_c3bbb9534a07f01e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_session_put_054d6a6eed1a0074_default_15(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_put_054d6a6eed1a0074(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, payload: ByteArray, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, attachment: ByteArray?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle2: io.zenoh.jni.NativeHandle? = try { if (encodingPresent) (if (true && encodingSomeVariant == 1) requireNotNull(encodingSomeVariant1) { "null handle" } else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1, __pb_handle2) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { payload } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (encodingPresent) run { val value = encodingSomeVariant; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { if (encodingPresent) encodingSomeVariant0Id else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { if (encodingPresent) if (((true) && (encodingSomeVariant == 0)) && (encodingSomeVariant0Schema != null)) requireNotNull(requireNotNull(encodingSomeVariant0Schema)) { "invalid option payload" } else null else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { __pb_handle2?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { if (congestionControl != null) run { val value = requireNotNull(congestionControl).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { if (priority != null) run { val value = requireNotNull(priority).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument11 = try { (if (express != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument12 = try { if (express != null) requireNotNull(express) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument13 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument14 = try { if (reliability != null) run { val value = requireNotNull(reliability).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument15 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_put_054d6a6eed1a0074(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10, nativeArgument11, nativeArgument12, nativeArgument13, nativeArgument14, nativeArgument15) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_session_delete_bca30eb876431dd3_default_9(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_delete_bca30eb876431dd3(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, attachment: ByteArray?, reliability: io.zenoh.jni.qos.Reliability?, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (congestionControl != null) run { val value = requireNotNull(congestionControl).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (priority != null) run { val value = requireNotNull(priority).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { (if (express != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { if (express != null) requireNotNull(express) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { if (reliability != null) run { val value = requireNotNull(reliability).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_delete_bca30eb876431dd3(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_session_declare_subscriber_a8ac8870ceaf4234_default_6(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_declare_subscriber_a8ac8870ceaf4234(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: String?, raw1: Long, raw2: Int, raw3: ByteArray?, raw4: Int, raw5: Int, raw6: Long, raw7: ByteArray?, raw8: Boolean, raw9: Int, raw10: Int, raw11: Long, raw12: Int, raw13: Int, raw14: ByteArray?, raw15: Long, raw16: Long) {
        var callbackCleanupFailure: Throwable? = null
        var callbackOutput0_g0_g1_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g0_g8_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_0: String
        lateinit var callbackArgument0_1: io.zenoh.jni.bytes.ZBytes
        var callbackArgument0_2: Int = 0
        var callbackArgument0_3: ByteArray? = null
        lateinit var callbackArgument0_4: io.zenoh.jni.sample.SampleKind
        var callbackArgument0_5: io.zenoh.jni.time.Timestamp? = null
        var callbackArgument0_6: Boolean = false
        lateinit var callbackArgument0_7: io.zenoh.jni.qos.Priority
        lateinit var callbackArgument0_8: io.zenoh.jni.qos.CongestionControl
        var callbackArgument0_9: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_10: io.zenoh.jni.qos.Reliability
        var callbackArgument0_11: io.zenoh.jni.sample.SourceInfo? = null
        try {
            callbackOutput0_g0_g1_0 = io.zenoh.jni.bytes.ZBytes(raw1 as Long)
            if (raw3 != null) {
            }
            if (raw5 == 1) {
            }
            if (raw11 != 0L) {
            callbackOutput0_g0_g8_g0_0 = io.zenoh.jni.bytes.ZBytes(raw11 as Long)
            }
            if (raw13 == 1) {
            }
            callbackArgument0_0 = raw0 as String
            callbackArgument0_1 = requireNotNull(callbackOutput0_g0_g1_0)
            callbackArgument0_2 = raw2 as Int
            callbackArgument0_3 = if (raw3 != null) raw3 as ByteArray else null
            callbackArgument0_4 = io.zenoh.jni.sample.SampleKind.fromWire(raw4 as Int)
            callbackArgument0_5 = if (raw5 == 1) io.zenoh.jni.time.Timestamp((raw6 as Long).toULong(), raw7 as ByteArray) else null
            callbackArgument0_6 = raw8 as Boolean
            callbackArgument0_7 = io.zenoh.jni.qos.Priority.fromWire(raw9 as Int)
            callbackArgument0_8 = io.zenoh.jni.qos.CongestionControl.fromWire(raw10 as Int)
            callbackArgument0_9 = if (raw11 != 0L) requireNotNull(callbackOutput0_g0_g8_g0_0) else null
            callbackArgument0_10 = io.zenoh.jni.qos.Reliability.fromWire(raw12 as Int)
            callbackArgument0_11 = if (raw13 == 1) io.zenoh.jni.sample.SourceInfo(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw14 as ByteArray), raw15 as Long), raw16 as Long) else null
        } catch (failure: Throwable) {
            try { val owner = callbackOutput0_g0_g1_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw1 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            if (raw11 != 0L) {
            try { val owner = callbackOutput0_g0_g8_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw11 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2, callbackArgument0_3, callbackArgument0_4, callbackArgument0_5, callbackArgument0_6, callbackArgument0_7, callbackArgument0_8, callbackArgument0_9, callbackArgument0_10, callbackArgument0_11)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run() {
        var callbackCleanupFailure: Throwable? = null
        try {
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        onClose.run()

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_declare_subscriber_a8ac8870ceaf4234(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.pubsub.Subscriber? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Subscriber_81e59bc1300040ee(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.pubsub.Subscriber? = null
        try {
            output0 = io.zenoh.jni.pubsub.Subscriber(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Subscriber_81e59bc1300040ee(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_session_declare_advanced_subscriber_a6bb99a477ae19ac_default_10(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedSubscriber> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_declare_advanced_subscriber_a6bb99a477ae19ac(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, history: io.zenoh.jni.pubsub.HistoryConfig?, recovery: io.zenoh.jni.pubsub.RecoveryConfig?, queryTimeout: ULong?, subscriberDetection: Boolean?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.AdvancedSubscriber>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.AdvancedSubscriber>): io.zenoh.jni.pubsub.AdvancedSubscriber = run {
    val p5_w3_f0_some_tag = try { if (recovery != null) (if (requireNotNull(recovery).mode != null) (when (val value = requireNotNull(requireNotNull(requireNotNull(recovery).mode))) { is io.zenoh.jni.pubsub.RecoveryMode.PeriodicQueries -> 0
is io.zenoh.jni.pubsub.RecoveryMode.Heartbeat -> 1 }) else (0)) else (0) } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: String?, raw1: Long, raw2: Int, raw3: ByteArray?, raw4: Int, raw5: Int, raw6: Long, raw7: ByteArray?, raw8: Boolean, raw9: Int, raw10: Int, raw11: Long, raw12: Int, raw13: Int, raw14: ByteArray?, raw15: Long, raw16: Long) {
        var callbackCleanupFailure: Throwable? = null
        var callbackOutput0_g0_g1_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g0_g8_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_0: String
        lateinit var callbackArgument0_1: io.zenoh.jni.bytes.ZBytes
        var callbackArgument0_2: Int = 0
        var callbackArgument0_3: ByteArray? = null
        lateinit var callbackArgument0_4: io.zenoh.jni.sample.SampleKind
        var callbackArgument0_5: io.zenoh.jni.time.Timestamp? = null
        var callbackArgument0_6: Boolean = false
        lateinit var callbackArgument0_7: io.zenoh.jni.qos.Priority
        lateinit var callbackArgument0_8: io.zenoh.jni.qos.CongestionControl
        var callbackArgument0_9: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_10: io.zenoh.jni.qos.Reliability
        var callbackArgument0_11: io.zenoh.jni.sample.SourceInfo? = null
        try {
            callbackOutput0_g0_g1_0 = io.zenoh.jni.bytes.ZBytes(raw1 as Long)
            if (raw3 != null) {
            }
            if (raw5 == 1) {
            }
            if (raw11 != 0L) {
            callbackOutput0_g0_g8_g0_0 = io.zenoh.jni.bytes.ZBytes(raw11 as Long)
            }
            if (raw13 == 1) {
            }
            callbackArgument0_0 = raw0 as String
            callbackArgument0_1 = requireNotNull(callbackOutput0_g0_g1_0)
            callbackArgument0_2 = raw2 as Int
            callbackArgument0_3 = if (raw3 != null) raw3 as ByteArray else null
            callbackArgument0_4 = io.zenoh.jni.sample.SampleKind.fromWire(raw4 as Int)
            callbackArgument0_5 = if (raw5 == 1) io.zenoh.jni.time.Timestamp((raw6 as Long).toULong(), raw7 as ByteArray) else null
            callbackArgument0_6 = raw8 as Boolean
            callbackArgument0_7 = io.zenoh.jni.qos.Priority.fromWire(raw9 as Int)
            callbackArgument0_8 = io.zenoh.jni.qos.CongestionControl.fromWire(raw10 as Int)
            callbackArgument0_9 = if (raw11 != 0L) requireNotNull(callbackOutput0_g0_g8_g0_0) else null
            callbackArgument0_10 = io.zenoh.jni.qos.Reliability.fromWire(raw12 as Int)
            callbackArgument0_11 = if (raw13 == 1) io.zenoh.jni.sample.SourceInfo(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw14 as ByteArray), raw15 as Long), raw16 as Long) else null
        } catch (failure: Throwable) {
            try { val owner = callbackOutput0_g0_g1_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw1 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            if (raw11 != 0L) {
            try { val owner = callbackOutput0_g0_g8_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw11 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2, callbackArgument0_3, callbackArgument0_4, callbackArgument0_5, callbackArgument0_6, callbackArgument0_7, callbackArgument0_8, callbackArgument0_9, callbackArgument0_10, callbackArgument0_11)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run() {
        var callbackCleanupFailure: Throwable? = null
        try {
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        onClose.run()

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { (if (history != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { if (history != null) requireNotNull(history).detect_late_publishers else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { if (history != null) (if (requireNotNull(history).max_samples != null) 1 else 0) else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { if (history != null) if (requireNotNull(history).max_samples != null) requireNotNull(requireNotNull(history).max_samples).toLong() else 0L else 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { if (history != null) (if (requireNotNull(history).max_age != null) 1 else 0) else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument11 = try { if (history != null) if (requireNotNull(history).max_age != null) requireNotNull(requireNotNull(history).max_age) else 0.0 else 0.0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument12 = try { (if (recovery != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument13 = try { if (recovery != null) if (requireNotNull(recovery).mode != null) run { val value = p5_w3_f0_some_tag; require(value != -2) { "invalid option payload" }; value } else -2 else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument14 = try { if (recovery != null) if (requireNotNull(recovery).mode != null) (if (p5_w3_f0_some_tag == 0) (requireNotNull(requireNotNull(requireNotNull(recovery).mode)) as io.zenoh.jni.pubsub.RecoveryMode.PeriodicQueries).v0 else 0uL).toLong() else 0L else 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument15 = try { if (recovery != null) if (requireNotNull(recovery).retention_period != null) run { val value = requireNotNull(requireNotNull(recovery).retention_period).toLong(); require(value != -1L) { "invalid option payload" }; value } else -1L else 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument16 = try { if (queryTimeout != null) run { val value = requireNotNull(queryTimeout).toLong(); require(value != -1L) { "invalid option payload" }; value } else -1L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument17 = try { (if (subscriberDetection != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument18 = try { if (subscriberDetection != null) requireNotNull(subscriberDetection) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument19 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument20 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_declare_advanced_subscriber_a6bb99a477ae19ac(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10, nativeArgument11, nativeArgument12, nativeArgument13, nativeArgument14, nativeArgument15, nativeArgument16, nativeArgument17, nativeArgument18, nativeArgument19, nativeArgument20) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.pubsub.AdvancedSubscriber? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_AdvancedSubscriber_f9e086bd5e9c2354(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.pubsub.AdvancedSubscriber? = null
        try {
            output0 = io.zenoh.jni.pubsub.AdvancedSubscriber(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_AdvancedSubscriber_f9e086bd5e9c2354(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_session_declare_querier_00c2a27d63e433b1_default_11(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Querier> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_declare_querier_00c2a27d63e433b1(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, target: io.zenoh.jni.query.QueryTarget?, consolidation: io.zenoh.jni.query.ConsolidationMode?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, timeoutMs: Long?, acceptReplies: io.zenoh.jni.query.ReplyKeyExpr?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Querier>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.query.Querier>): io.zenoh.jni.query.Querier = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (target != null) run { val value = requireNotNull(target).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (consolidation != null) run { val value = requireNotNull(consolidation).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { if (congestionControl != null) run { val value = requireNotNull(congestionControl).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { if (priority != null) run { val value = requireNotNull(priority).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { (if (express != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { if (express != null) requireNotNull(express) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { (if (timeoutMs != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument11 = try { if (timeoutMs != null) requireNotNull(timeoutMs) else 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument12 = try { if (acceptReplies != null) run { val value = requireNotNull(acceptReplies).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument13 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument14 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_declare_querier_00c2a27d63e433b1(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10, nativeArgument11, nativeArgument12, nativeArgument13, nativeArgument14) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.query.Querier? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Querier_41423cda763da995(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.query.Querier? = null
        try {
            output0 = io.zenoh.jni.query.Querier(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Querier_41423cda763da995(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_session_declare_queryable_4a55c396e06f95b9_default_7(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Queryable> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_declare_queryable_4a55c396e06f95b9(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, complete: Boolean?, callback: io.zenoh.jni.query.QueryCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.query.Queryable>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.query.Queryable>): io.zenoh.jni.query.Queryable = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { (if (complete != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (complete != null) requireNotNull(complete) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: String?, raw1: String?, raw2: Long, raw3: Int, raw4: ByteArray?, raw5: Long, raw6: Int, raw7: Long) {
        var callbackCleanupFailure: Throwable? = null
        var callbackOutput0_g2_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g4_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g6_0: io.zenoh.jni.query.Query? = null
        lateinit var callbackArgument0_0: String
        lateinit var callbackArgument0_1: String
        var callbackArgument0_2: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_3: Boolean = false
        var callbackArgument0_4: Int? = null
        var callbackArgument0_5: ByteArray? = null
        var callbackArgument0_6: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_7: io.zenoh.jni.query.ReplyKeyExpr
        lateinit var callbackArgument0_8: io.zenoh.jni.query.Query
        try {
            if (raw2 != 0L) {
            callbackOutput0_g2_g0_0 = io.zenoh.jni.bytes.ZBytes(raw2 as Long)
            }
            if (raw3 != -1) {
            if (raw4 != null) {
            }
            }
            if (raw5 != 0L) {
            callbackOutput0_g4_g0_0 = io.zenoh.jni.bytes.ZBytes(raw5 as Long)
            }
            callbackOutput0_g6_0 = io.zenoh.jni.query.Query(raw7 as Long)
            callbackArgument0_0 = raw0 as String
            callbackArgument0_1 = raw1 as String
            callbackArgument0_2 = if (raw2 != 0L) requireNotNull(callbackOutput0_g2_g0_0) else null
            callbackArgument0_3 = raw3 != -1
            callbackArgument0_4 = if (raw3 != -1) raw3 as Int else null
            callbackArgument0_5 = if (raw3 != -1) if (raw4 != null) raw4 as ByteArray else null else null
            callbackArgument0_6 = if (raw5 != 0L) requireNotNull(callbackOutput0_g4_g0_0) else null
            callbackArgument0_7 = io.zenoh.jni.query.ReplyKeyExpr.fromWire(raw6 as Int)
            callbackArgument0_8 = requireNotNull(callbackOutput0_g6_0)
        } catch (failure: Throwable) {
            if (raw2 != 0L) {
            try { val owner = callbackOutput0_g2_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw2 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            if (raw5 != 0L) {
            try { val owner = callbackOutput0_g4_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw5 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            try { val owner = callbackOutput0_g6_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Query_6617157b3e534386(raw7 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2, callbackArgument0_3, callbackArgument0_4, callbackArgument0_5, callbackArgument0_6, callbackArgument0_7, callbackArgument0_8)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run() {
        var callbackCleanupFailure: Throwable? = null
        try {
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        onClose.run()

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_declare_queryable_4a55c396e06f95b9(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.query.Queryable? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Queryable_e5325675072d6472(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.query.Queryable? = null
        try {
            output0 = io.zenoh.jni.query.Queryable(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Queryable_e5325675072d6472(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_session_declare_keyexpr_ce6d14e382b5a4eb_default_2(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_declare_keyexpr_ce6d14e382b5a4eb(session: io.zenoh.jni.session.Session, keyExpr: String, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.keyexpr.KeyExpr>): io.zenoh.jni.keyexpr.KeyExpr = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExpr } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_declare_keyexpr_ce6d14e382b5a4eb(nativeArgument0, nativeArgument1, nativeArgument2) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.keyexpr.KeyExpr? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.keyexpr.KeyExpr? = null
        try {
            output0 = io.zenoh.jni.keyexpr.KeyExpr(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_KeyExpr_e70587c32b0ad53e(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_session_undeclare_keyexpr_9d80cab544cc09bf_default_2(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_undeclare_keyexpr_9d80cab544cc09bf(session: io.zenoh.jni.session.Session, keyExpr: io.zenoh.jni.keyexpr.KeyExpr, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { keyExpr } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_undeclare_keyexpr_9d80cab544cc09bf(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_session_get_ac81bb2c4c031a4e_default_18(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_get_ac81bb2c4c031a4e(session: io.zenoh.jni.session.Session, selector: io.zenoh.jni.query.Selector, timeoutMs: Long?, target: io.zenoh.jni.query.QueryTarget?, consolidation: io.zenoh.jni.query.ConsolidationMode?, acceptReplies: io.zenoh.jni.query.ReplyKeyExpr?, congestionControl: io.zenoh.jni.qos.CongestionControl?, priority: io.zenoh.jni.qos.Priority?, express: Boolean?, payload: ByteArray?, encodingPresent: Boolean, encodingSomeVariant: Int, encodingSomeVariant0Id: Int, encodingSomeVariant0Schema: ByteArray?, encodingSomeVariant1: io.zenoh.jni.bytes.Encoding?, attachment: ByteArray?, callback: io.zenoh.jni.query.ReplyCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val __pb_p1_w1_field0 = try { selector.key_expr } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
val __pb_p1_w1_field1 = try { selector.parameters } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { __pb_p1_w1_field0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle2: io.zenoh.jni.NativeHandle? = try { if (encodingPresent) (if (true && encodingSomeVariant == 1) requireNotNull(encodingSomeVariant1) { "null handle" } else null) else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1, __pb_handle2) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { __pb_p1_w1_field1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { (if (timeoutMs != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { if (timeoutMs != null) requireNotNull(timeoutMs) else 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { if (target != null) run { val value = requireNotNull(target).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { if (consolidation != null) run { val value = requireNotNull(consolidation).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { if (acceptReplies != null) run { val value = requireNotNull(acceptReplies).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { if (congestionControl != null) run { val value = requireNotNull(congestionControl).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument9 = try { if (priority != null) run { val value = requireNotNull(priority).wireValue; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument10 = try { (if (express != null) 1 else 0) } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument11 = try { if (express != null) requireNotNull(express) else false } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument12 = try { if (payload != null) requireNotNull(requireNotNull(payload)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument13 = try { if (encodingPresent) run { val value = encodingSomeVariant; require(value != -1) { "invalid option payload" }; value } else -1 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument14 = try { if (encodingPresent) encodingSomeVariant0Id else 0 } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument15 = try { if (encodingPresent) if (((true) && (encodingSomeVariant == 0)) && (encodingSomeVariant0Schema != null)) requireNotNull(requireNotNull(encodingSomeVariant0Schema)) { "invalid option payload" } else null else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument16 = try { __pb_handle2?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument17 = try { if (attachment != null) requireNotNull(requireNotNull(attachment)) { "invalid option payload" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument18 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: Int, raw1: ByteArray?, raw2: Long, raw3: Boolean, raw4: String?, raw5: Long, raw6: Int, raw7: ByteArray?, raw8: Int, raw9: Int, raw10: Long, raw11: ByteArray?, raw12: Boolean, raw13: Int, raw14: Int, raw15: Long, raw16: Int, raw17: Int, raw18: ByteArray?, raw19: Long, raw20: Long, raw21: Long, raw22: Int, raw23: ByteArray?) {
        var callbackCleanupFailure: Throwable? = null
        var callbackOutput0_g2_g0_g0_g1_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g2_g0_g0_g8_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g3_g0_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_0: io.zenoh.jni.pubsub.EntityGlobalId? = null
        var callbackArgument0_1: Boolean = false
        var callbackArgument0_2: Boolean = false
        var callbackArgument0_3: String? = null
        var callbackArgument0_4: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_5: Int? = null
        var callbackArgument0_6: ByteArray? = null
        var callbackArgument0_7: io.zenoh.jni.sample.SampleKind? = null
        var callbackArgument0_8: io.zenoh.jni.time.Timestamp? = null
        var callbackArgument0_9: Boolean? = null
        var callbackArgument0_10: io.zenoh.jni.qos.Priority? = null
        var callbackArgument0_11: io.zenoh.jni.qos.CongestionControl? = null
        var callbackArgument0_12: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_13: io.zenoh.jni.qos.Reliability? = null
        var callbackArgument0_14: io.zenoh.jni.sample.SourceInfo? = null
        var callbackArgument0_15: Boolean = false
        var callbackArgument0_16: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_17: Int? = null
        var callbackArgument0_18: ByteArray? = null
        try {
            if (raw0 == 1) {
            }
            if (raw4 != null) {
            callbackOutput0_g2_g0_g0_g1_0 = io.zenoh.jni.bytes.ZBytes(raw5 as Long)
            if (raw7 != null) {
            }
            if (raw9 == 1) {
            }
            if (raw15 != 0L) {
            callbackOutput0_g2_g0_g0_g8_g0_0 = io.zenoh.jni.bytes.ZBytes(raw15 as Long)
            }
            if (raw17 == 1) {
            }
            }
            if (raw21 != 0L) {
            callbackOutput0_g3_g0_g0_0 = io.zenoh.jni.bytes.ZBytes(raw21 as Long)
            if (raw23 != null) {
            }
            }
            callbackArgument0_0 = if (raw0 == 1) io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw1 as ByteArray), raw2 as Long) else null
            callbackArgument0_1 = raw3 as Boolean
            callbackArgument0_2 = raw4 != null
            callbackArgument0_3 = if (raw4 != null) raw4 as String else null
            callbackArgument0_4 = if (raw4 != null) requireNotNull(callbackOutput0_g2_g0_g0_g1_0) else null
            callbackArgument0_5 = if (raw4 != null) raw6 as Int else null
            callbackArgument0_6 = if (raw4 != null) if (raw7 != null) raw7 as ByteArray else null else null
            callbackArgument0_7 = if (raw4 != null) io.zenoh.jni.sample.SampleKind.fromWire(raw8 as Int) else null
            callbackArgument0_8 = if (raw4 != null) if (raw9 == 1) io.zenoh.jni.time.Timestamp((raw10 as Long).toULong(), raw11 as ByteArray) else null else null
            callbackArgument0_9 = if (raw4 != null) raw12 as Boolean else null
            callbackArgument0_10 = if (raw4 != null) io.zenoh.jni.qos.Priority.fromWire(raw13 as Int) else null
            callbackArgument0_11 = if (raw4 != null) io.zenoh.jni.qos.CongestionControl.fromWire(raw14 as Int) else null
            callbackArgument0_12 = if (raw4 != null) if (raw15 != 0L) requireNotNull(callbackOutput0_g2_g0_g0_g8_g0_0) else null else null
            callbackArgument0_13 = if (raw4 != null) io.zenoh.jni.qos.Reliability.fromWire(raw16 as Int) else null
            callbackArgument0_14 = if (raw4 != null) if (raw17 == 1) io.zenoh.jni.sample.SourceInfo(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw18 as ByteArray), raw19 as Long), raw20 as Long) else null else null
            callbackArgument0_15 = raw21 != 0L
            callbackArgument0_16 = if (raw21 != 0L) requireNotNull(callbackOutput0_g3_g0_g0_0) else null
            callbackArgument0_17 = if (raw21 != 0L) raw22 as Int else null
            callbackArgument0_18 = if (raw21 != 0L) if (raw23 != null) raw23 as ByteArray else null else null
        } catch (failure: Throwable) {
            if (raw4 != null) {
            try { val owner = callbackOutput0_g2_g0_g0_g1_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw5 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            if (raw15 != 0L) {
            try { val owner = callbackOutput0_g2_g0_g0_g8_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw15 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            }
            if (raw21 != 0L) {
            try { val owner = callbackOutput0_g3_g0_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw21 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2, callbackArgument0_3, callbackArgument0_4, callbackArgument0_5, callbackArgument0_6, callbackArgument0_7, callbackArgument0_8, callbackArgument0_9, callbackArgument0_10, callbackArgument0_11, callbackArgument0_12, callbackArgument0_13, callbackArgument0_14, callbackArgument0_15, callbackArgument0_16, callbackArgument0_17, callbackArgument0_18)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument19 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run() {
        var callbackCleanupFailure: Throwable? = null
        try {
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        onClose.run()

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument20 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument21 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_get_ac81bb2c4c031a4e(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8, nativeArgument9, nativeArgument10, nativeArgument11, nativeArgument12, nativeArgument13, nativeArgument14, nativeArgument15, nativeArgument16, nativeArgument17, nativeArgument18, nativeArgument19, nativeArgument20, nativeArgument21) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_session_get_peers_zid_39dc3244e560a4c3_default_1(): io.zenoh.jni.JniErrorHandler<kotlin.collections.List<io.zenoh.jni.config.ZenohId>> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_get_peers_zid_39dc3244e560a4c3(session: io.zenoh.jni.session.Session, onError: io.zenoh.jni.JniErrorHandler<kotlin.collections.List<io.zenoh.jni.config.ZenohId>>): kotlin.collections.List<io.zenoh.jni.config.ZenohId> = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_get_peers_zid_39dc3244e560a4c3(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    var outputbulkReader: io.zenoh.jni.BulkReader? = null
var outputbulkRange: io.zenoh.jni.BulkRange? = null
var outputbulkList: kotlin.collections.MutableList<io.zenoh.jni.config.ZenohId>? = null
outputbulkReader = io.zenoh.jni.BulkReader(nativeResult as ByteArray)
outputbulkRange = requireNotNull(outputbulkReader).rows(((requireNotNull(outputbulkReader).range((0) + io.zenoh.jni.BulkLayouts.r371786142f0e11cb.offsets[0])) as io.zenoh.jni.BulkRange?), io.zenoh.jni.BulkLayouts.r9897f2523e012501.size)
outputbulkList = kotlin.collections.ArrayList(outputbulkRange!!.length)
for (outputbulkIndex in 0 until outputbulkRange!!.length) {
val outputbulkBase = outputbulkRange!!.offset + outputbulkIndex * io.zenoh.jni.BulkLayouts.r9897f2523e012501.size


outputbulkList!!.add(io.zenoh.jni.config.ZenohId((requireNotNull(outputbulkReader).bytes((outputbulkBase) + io.zenoh.jni.BulkLayouts.r9897f2523e012501.offsets[0])) as ByteArray))
}

requireNotNull(outputbulkList)
    } finally { returnCapture.release() }
}

private fun __pb_call_session_get_routers_zid_5c45bb27ff0ef207_default_1(): io.zenoh.jni.JniErrorHandler<kotlin.collections.List<io.zenoh.jni.config.ZenohId>> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_session_get_routers_zid_5c45bb27ff0ef207(session: io.zenoh.jni.session.Session, onError: io.zenoh.jni.JniErrorHandler<kotlin.collections.List<io.zenoh.jni.config.ZenohId>>): kotlin.collections.List<io.zenoh.jni.config.ZenohId> = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorEmpty_a7ee757e32992e01.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_session_get_routers_zid_5c45bb27ff0ef207(nativeArgument0, nativeArgument1) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onError.run(returnCapture.message) }

    var outputbulkReader: io.zenoh.jni.BulkReader? = null
var outputbulkRange: io.zenoh.jni.BulkRange? = null
var outputbulkList: kotlin.collections.MutableList<io.zenoh.jni.config.ZenohId>? = null
outputbulkReader = io.zenoh.jni.BulkReader(nativeResult as ByteArray)
outputbulkRange = requireNotNull(outputbulkReader).rows(((requireNotNull(outputbulkReader).range((0) + io.zenoh.jni.BulkLayouts.r371786142f0e11cb.offsets[0])) as io.zenoh.jni.BulkRange?), io.zenoh.jni.BulkLayouts.r9897f2523e012501.size)
outputbulkList = kotlin.collections.ArrayList(outputbulkRange!!.length)
for (outputbulkIndex in 0 until outputbulkRange!!.length) {
val outputbulkBase = outputbulkRange!!.offset + outputbulkIndex * io.zenoh.jni.BulkLayouts.r9897f2523e012501.size


outputbulkList!!.add(io.zenoh.jni.config.ZenohId((requireNotNull(outputbulkReader).bytes((outputbulkBase) + io.zenoh.jni.BulkLayouts.r9897f2523e012501.offsets[0])) as ByteArray))
}

requireNotNull(outputbulkList)
    } finally { returnCapture.release() }
}

private fun __pb_call_liveliness_declare_token_2dfdb2598c5b41aa_default_4(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.liveliness.LivelinessToken> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_liveliness_declare_token_2dfdb2598c5b41aa(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.liveliness.LivelinessToken>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.liveliness.LivelinessToken>): io.zenoh.jni.liveliness.LivelinessToken = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_liveliness_declare_token_2dfdb2598c5b41aa(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.liveliness.LivelinessToken? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_LivelinessToken_0a6996f31a5ffa43(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.liveliness.LivelinessToken? = null
        try {
            output0 = io.zenoh.jni.liveliness.LivelinessToken(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_LivelinessToken_0a6996f31a5ffa43(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}

private fun __pb_call_liveliness_get_1dc02f7deca9ee8b_default_7(): io.zenoh.jni.JniErrorHandler<Unit> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_liveliness_get_1dc02f7deca9ee8b(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, timeoutMs: Long, callback: io.zenoh.jni.query.ReplyCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<Unit>, onError: io.zenoh.jni.ErrorHandler<Unit>): Unit = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { timeoutMs } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: Int, raw1: ByteArray?, raw2: Long, raw3: Boolean, raw4: String?, raw5: Long, raw6: Int, raw7: ByteArray?, raw8: Int, raw9: Int, raw10: Long, raw11: ByteArray?, raw12: Boolean, raw13: Int, raw14: Int, raw15: Long, raw16: Int, raw17: Int, raw18: ByteArray?, raw19: Long, raw20: Long, raw21: Long, raw22: Int, raw23: ByteArray?) {
        var callbackCleanupFailure: Throwable? = null
        var callbackOutput0_g2_g0_g0_g1_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g2_g0_g0_g8_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g3_g0_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_0: io.zenoh.jni.pubsub.EntityGlobalId? = null
        var callbackArgument0_1: Boolean = false
        var callbackArgument0_2: Boolean = false
        var callbackArgument0_3: String? = null
        var callbackArgument0_4: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_5: Int? = null
        var callbackArgument0_6: ByteArray? = null
        var callbackArgument0_7: io.zenoh.jni.sample.SampleKind? = null
        var callbackArgument0_8: io.zenoh.jni.time.Timestamp? = null
        var callbackArgument0_9: Boolean? = null
        var callbackArgument0_10: io.zenoh.jni.qos.Priority? = null
        var callbackArgument0_11: io.zenoh.jni.qos.CongestionControl? = null
        var callbackArgument0_12: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_13: io.zenoh.jni.qos.Reliability? = null
        var callbackArgument0_14: io.zenoh.jni.sample.SourceInfo? = null
        var callbackArgument0_15: Boolean = false
        var callbackArgument0_16: io.zenoh.jni.bytes.ZBytes? = null
        var callbackArgument0_17: Int? = null
        var callbackArgument0_18: ByteArray? = null
        try {
            if (raw0 == 1) {
            }
            if (raw4 != null) {
            callbackOutput0_g2_g0_g0_g1_0 = io.zenoh.jni.bytes.ZBytes(raw5 as Long)
            if (raw7 != null) {
            }
            if (raw9 == 1) {
            }
            if (raw15 != 0L) {
            callbackOutput0_g2_g0_g0_g8_g0_0 = io.zenoh.jni.bytes.ZBytes(raw15 as Long)
            }
            if (raw17 == 1) {
            }
            }
            if (raw21 != 0L) {
            callbackOutput0_g3_g0_g0_0 = io.zenoh.jni.bytes.ZBytes(raw21 as Long)
            if (raw23 != null) {
            }
            }
            callbackArgument0_0 = if (raw0 == 1) io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw1 as ByteArray), raw2 as Long) else null
            callbackArgument0_1 = raw3 as Boolean
            callbackArgument0_2 = raw4 != null
            callbackArgument0_3 = if (raw4 != null) raw4 as String else null
            callbackArgument0_4 = if (raw4 != null) requireNotNull(callbackOutput0_g2_g0_g0_g1_0) else null
            callbackArgument0_5 = if (raw4 != null) raw6 as Int else null
            callbackArgument0_6 = if (raw4 != null) if (raw7 != null) raw7 as ByteArray else null else null
            callbackArgument0_7 = if (raw4 != null) io.zenoh.jni.sample.SampleKind.fromWire(raw8 as Int) else null
            callbackArgument0_8 = if (raw4 != null) if (raw9 == 1) io.zenoh.jni.time.Timestamp((raw10 as Long).toULong(), raw11 as ByteArray) else null else null
            callbackArgument0_9 = if (raw4 != null) raw12 as Boolean else null
            callbackArgument0_10 = if (raw4 != null) io.zenoh.jni.qos.Priority.fromWire(raw13 as Int) else null
            callbackArgument0_11 = if (raw4 != null) io.zenoh.jni.qos.CongestionControl.fromWire(raw14 as Int) else null
            callbackArgument0_12 = if (raw4 != null) if (raw15 != 0L) requireNotNull(callbackOutput0_g2_g0_g0_g8_g0_0) else null else null
            callbackArgument0_13 = if (raw4 != null) io.zenoh.jni.qos.Reliability.fromWire(raw16 as Int) else null
            callbackArgument0_14 = if (raw4 != null) if (raw17 == 1) io.zenoh.jni.sample.SourceInfo(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw18 as ByteArray), raw19 as Long), raw20 as Long) else null else null
            callbackArgument0_15 = raw21 != 0L
            callbackArgument0_16 = if (raw21 != 0L) requireNotNull(callbackOutput0_g3_g0_g0_0) else null
            callbackArgument0_17 = if (raw21 != 0L) raw22 as Int else null
            callbackArgument0_18 = if (raw21 != 0L) if (raw23 != null) raw23 as ByteArray else null else null
        } catch (failure: Throwable) {
            if (raw4 != null) {
            try { val owner = callbackOutput0_g2_g0_g0_g1_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw5 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            if (raw15 != 0L) {
            try { val owner = callbackOutput0_g2_g0_g0_g8_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw15 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            }
            if (raw21 != 0L) {
            try { val owner = callbackOutput0_g3_g0_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw21 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2, callbackArgument0_3, callbackArgument0_4, callbackArgument0_5, callbackArgument0_6, callbackArgument0_7, callbackArgument0_8, callbackArgument0_9, callbackArgument0_10, callbackArgument0_11, callbackArgument0_12, callbackArgument0_13, callbackArgument0_14, callbackArgument0_15, callbackArgument0_16, callbackArgument0_17, callbackArgument0_18)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run() {
        var callbackCleanupFailure: Throwable? = null
        try {
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        onClose.run()

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_liveliness_get_1dc02f7deca9ee8b(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7) } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { return@run onBindingError.run(failure.message) }
    if (returnCapture.status == 2) {
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
    return@run
    } finally { returnCapture.release() }
}

private fun __pb_call_liveliness_declare_subscriber_8876d865ece1bf09_default_7(): io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber> = io.zenoh.jni.JniErrorHandler { message -> throw IllegalArgumentException(message) }

private fun __pb_call_liveliness_declare_subscriber_8876d865ece1bf09(session: io.zenoh.jni.session.Session, keyExprVariant: Int, keyExprVariant0S: String?, keyExprVariant1: io.zenoh.jni.keyexpr.KeyExpr?, history: Boolean, callback: io.zenoh.jni.sample.SampleCallback, onClose: io.zenoh.jni.VoidCallback, onBindingError: io.zenoh.jni.JniErrorHandler<io.zenoh.jni.pubsub.Subscriber>, onError: io.zenoh.jni.ErrorHandler<io.zenoh.jni.pubsub.Subscriber>): io.zenoh.jni.pubsub.Subscriber = run {
    val returnCapture = io.zenoh.jni.Return_Empty_ErrorString1_6b62d91b16305083.acquire()
    try {
val nativeResult = try { run { val __pb_handle0: io.zenoh.jni.NativeHandle? = try { session } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; val __pb_handle1: io.zenoh.jni.NativeHandle? = try { if (keyExprVariant == 1) requireNotNull(keyExprVariant1) { "null handle" } else null } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid handle") }; io.zenoh.jni.withGcHandleLocks(__pb_handle0, __pb_handle1) { val ownership = LongArray(1) { -1L }
        try { run { val nativeArgument0 = try { __pb_handle0?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument1 = try { keyExprVariant } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument2 = try { keyExprVariant0S } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument3 = try { __pb_handle1?.raw ?: 0L } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument4 = try { history } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument5 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run(raw0: String?, raw1: Long, raw2: Int, raw3: ByteArray?, raw4: Int, raw5: Int, raw6: Long, raw7: ByteArray?, raw8: Boolean, raw9: Int, raw10: Int, raw11: Long, raw12: Int, raw13: Int, raw14: ByteArray?, raw15: Long, raw16: Long) {
        var callbackCleanupFailure: Throwable? = null
        var callbackOutput0_g0_g1_0: io.zenoh.jni.bytes.ZBytes? = null
        var callbackOutput0_g0_g8_g0_0: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_0: String
        lateinit var callbackArgument0_1: io.zenoh.jni.bytes.ZBytes
        var callbackArgument0_2: Int = 0
        var callbackArgument0_3: ByteArray? = null
        lateinit var callbackArgument0_4: io.zenoh.jni.sample.SampleKind
        var callbackArgument0_5: io.zenoh.jni.time.Timestamp? = null
        var callbackArgument0_6: Boolean = false
        lateinit var callbackArgument0_7: io.zenoh.jni.qos.Priority
        lateinit var callbackArgument0_8: io.zenoh.jni.qos.CongestionControl
        var callbackArgument0_9: io.zenoh.jni.bytes.ZBytes? = null
        lateinit var callbackArgument0_10: io.zenoh.jni.qos.Reliability
        var callbackArgument0_11: io.zenoh.jni.sample.SourceInfo? = null
        try {
            callbackOutput0_g0_g1_0 = io.zenoh.jni.bytes.ZBytes(raw1 as Long)
            if (raw3 != null) {
            }
            if (raw5 == 1) {
            }
            if (raw11 != 0L) {
            callbackOutput0_g0_g8_g0_0 = io.zenoh.jni.bytes.ZBytes(raw11 as Long)
            }
            if (raw13 == 1) {
            }
            callbackArgument0_0 = raw0 as String
            callbackArgument0_1 = requireNotNull(callbackOutput0_g0_g1_0)
            callbackArgument0_2 = raw2 as Int
            callbackArgument0_3 = if (raw3 != null) raw3 as ByteArray else null
            callbackArgument0_4 = io.zenoh.jni.sample.SampleKind.fromWire(raw4 as Int)
            callbackArgument0_5 = if (raw5 == 1) io.zenoh.jni.time.Timestamp((raw6 as Long).toULong(), raw7 as ByteArray) else null
            callbackArgument0_6 = raw8 as Boolean
            callbackArgument0_7 = io.zenoh.jni.qos.Priority.fromWire(raw9 as Int)
            callbackArgument0_8 = io.zenoh.jni.qos.CongestionControl.fromWire(raw10 as Int)
            callbackArgument0_9 = if (raw11 != 0L) requireNotNull(callbackOutput0_g0_g8_g0_0) else null
            callbackArgument0_10 = io.zenoh.jni.qos.Reliability.fromWire(raw12 as Int)
            callbackArgument0_11 = if (raw13 == 1) io.zenoh.jni.sample.SourceInfo(io.zenoh.jni.pubsub.EntityGlobalId(io.zenoh.jni.config.ZenohId(raw14 as ByteArray), raw15 as Long), raw16 as Long) else null
        } catch (failure: Throwable) {
            try { val owner = callbackOutput0_g0_g1_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw1 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            if (raw11 != 0L) {
            try { val owner = callbackOutput0_g0_g8_g0_0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_ZBytes_a5104518053d59cb(raw11 as Long) } catch (cleanup: Throwable) { if (callbackCleanupFailure == null) callbackCleanupFailure = cleanup else if (callbackCleanupFailure !== cleanup) callbackCleanupFailure!!.addSuppressed(cleanup) }
            }
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        callback.run(callbackArgument0_0, callbackArgument0_1, callbackArgument0_2, callbackArgument0_3, callbackArgument0_4, callbackArgument0_5, callbackArgument0_6, callbackArgument0_7, callbackArgument0_8, callbackArgument0_9, callbackArgument0_10, callbackArgument0_11)

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument6 = try { object {
    @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE", "UNCHECKED_CAST", "UNNECESSARY_NOT_NULL_ASSERTION", "USELESS_CAST", "VARIABLE_WITH_REDUNDANT_INITIALIZER")
    fun run() {
        var callbackCleanupFailure: Throwable? = null
        try {
        } catch (failure: Throwable) {
            callbackCleanupFailure?.let { if (failure !== it) failure.addSuppressed(it) }
            throw failure
        }
        onClose.run()

    }
} } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument7 = try { ownership } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; val nativeArgument8 = try { returnCapture } catch (failure: IllegalArgumentException) { throw io.zenoh.jni.HandleValidationFailure(failure.message ?: "invalid input") }; io.zenoh.jni.JNINative.call_liveliness_declare_subscriber_8876d865ece1bf09(nativeArgument0, nativeArgument1, nativeArgument2, nativeArgument3, nativeArgument4, nativeArgument5, nativeArgument6, nativeArgument7, nativeArgument8) } } finally { if (ownership[0] >= 0L) { val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { it.markConsumed() }; __pb_handle1?.let { __pb_consume(it) } } else { var remaining = -1L - ownership[0]; val __pb_consume: (io.zenoh.jni.NativeHandle) -> Unit = { handle -> if (remaining > 0L) { handle.markConsumed(); remaining-- } }; __pb_handle1?.let { __pb_consume(it) } } } } } } catch (failure: io.zenoh.jni.HandleValidationFailure) { returnCapture.bindingError(failure.message, false); 0L }
    if (returnCapture.status == 2) { if (returnCapture.discardSuccess) { val failure = IllegalArgumentException(returnCapture.message);         var output0: io.zenoh.jni.pubsub.Subscriber? = null
             try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Subscriber_81e59bc1300040ee(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
 }
        return@run onBindingError.run(returnCapture.message) }
    if (returnCapture.status == 3) return@run run {
onError.run(returnCapture.d0 as String) }
            var output0: io.zenoh.jni.pubsub.Subscriber? = null
        try {
            output0 = io.zenoh.jni.pubsub.Subscriber(nativeResult)
            requireNotNull(output0)
        } catch (failure: Throwable) {
            try { val owner = output0; if (owner != null) owner.close() else io.zenoh.jni.JNINative.drop_Subscriber_81e59bc1300040ee(nativeResult) } catch (cleanup: Throwable) { if (failure !== cleanup) failure.addSuppressed(cleanup) }
            throw failure
        }
    } finally { returnCapture.release() }
}
