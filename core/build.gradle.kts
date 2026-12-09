plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    implementation(projects.okochatApi)
    implementation(projects.okochatBridgeProtocol)
    implementation(libs.codec4j.api)
    implementation(libs.codec4j.io.yaml)
    implementation(libs.event4j.tree)

    compileOnly(libs.adventure.text.minimessage)
}
