// Binding-local `Duration` millisecond converters referenced by the generated
// bindings (declared via `convert!(Duration)` in build.rs).
mod duration;
pub use duration::{duration_from_millis, duration_to_millis};

// NativeLibrary owns loading. Generated entry points receive class tokens
// and callback receivers before a native worker needs them.
// Keep template-specific lint allowances local to the generated JNI code.
#[allow(unused_variables)]
mod bindings {
    use zenoh_flat::ZENOH_ID_MAX_SIZE;
    include!("generated_bindings.rs");
}

// Hand-written ZBytes serialization JNI. Java-specific (walks reflect.Type,
// builds java.util collections), so it lives here rather than in the
// language-agnostic zenoh-flat. It delivers errors synchronously to its
// object-returning JVM callback.
#[cfg(feature = "zenoh-ext")]
mod zbytes;
