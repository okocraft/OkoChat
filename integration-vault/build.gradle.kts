plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    implementation(projects.okochatIntegration)

    compileOnly(libs.platform.paper)
    compileOnly(libs.integration.vault)
}
