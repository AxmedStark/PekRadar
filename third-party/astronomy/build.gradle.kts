plugins {
    alias(libs.plugins.pek.jvm.library)
}

// Not our code, see README.md. It is outside of `src`, so the format check and detekt leave it as it came.
sourceSets.main {
    kotlin.srcDir("kotlin")
}
