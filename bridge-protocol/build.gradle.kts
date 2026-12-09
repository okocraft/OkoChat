plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    compileOnlyApi(libs.annotations)
    compileOnlyApi(libs.adventure)
    compileOnlyApi(libs.adventure.text.serializer.gson)
    compileOnlyApi(libs.slf4j)
}
