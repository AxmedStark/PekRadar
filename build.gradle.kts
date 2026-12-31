// Plugins are declared here so their versions resolve from the catalog, and
// applied per-module by the convention plugins in pek-platform.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.roborazzi) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.spotless) apply false
    alias(libs.plugins.kover) apply false
    // Format, detekt and test coverage of the whole repo.
    alias(libs.plugins.pek.checks)
}

// Not our code, so its lines do not count.
kover {
    reports {
        filters {
            excludes {
                packages("io.github.cosinekitty.astronomy")
            }
        }
    }
}
