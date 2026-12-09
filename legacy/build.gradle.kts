plugins {
    alias(libs.plugins.velocityPlugin)
}

repositories {
    mavenCentral()
}

velocityPlugin {
    velocity(libs.platform.velocity)
    jarName = "OkoChat-Legacy-${project.version}"
}

tests { junit(libs.junit.bom) }

dependencies {
    implementation(projects.okochatApi)
    implementation(projects.okochatCore)
    implementation(projects.okochatBridgeProtocol)
    implementation(projects.okochatIntegration)
    implementation(projects.okochatIntegrationLuckperms)
    implementation(projects.okochatPlatformVelocity)

    testImplementation(libs.adventure)
    testImplementation(libs.adventure.text.minimessage)
    testImplementation(libs.adventure.text.serializer.gson)
    testImplementation(libs.adventure.text.serializer.legacy)
    testImplementation(libs.adventure.text.serializer.plain)
    testRuntimeOnly(libs.slf4j.simple)
}
