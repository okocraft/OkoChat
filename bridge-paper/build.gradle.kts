plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
}

paperPlugin {
    paper(libs.platform.paper)
    paperDescriptor()
    jarName = "OkoChatBridge-Paper-${project.version}"
}

dependencies {
    implementation(projects.okochatBridgeProtocol)
    implementation(projects.okochatIntegration)
    implementation(projects.okochatIntegrationLuckperms)
    implementation(projects.okochatIntegrationPlaceholderapi)
    implementation(projects.okochatIntegrationVault)
}
