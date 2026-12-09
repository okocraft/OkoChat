plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    implementation(projects.okochatApi)
    implementation(projects.okochatCore)
    implementation(projects.okochatBridgeProtocol)

    compileOnly(libs.platform.velocity)
}
