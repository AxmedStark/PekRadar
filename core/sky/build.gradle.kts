plugins {
    alias(libs.plugins.pek.jvm.library)
}

dependencies {
    implementation(projects.thirdParty.astronomy)

    testImplementation(libs.truth)
}
