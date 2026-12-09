plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    compileOnlyApi(libs.annotations)
}
