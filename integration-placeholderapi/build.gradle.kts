plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    compileOnly(libs.annotations)
    compileOnly(libs.platform.paper)
    compileOnly(libs.integration.placeholderapi)
}
