plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    api(libs.event4j.api)
    api(libs.jfun.result)

    compileOnlyApi(libs.annotations)
    compileOnlyApi(libs.adventure)
    compileOnlyApi(libs.slf4j)
}
