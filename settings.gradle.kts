pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}

// Not in the modules: a module that declares a repository itself would not see the others.
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        // Only what the platform APIs' POMs need from the PaperMC repository; the rest comes from Maven Central.
        maven("https://repo.papermc.io/repository/maven-public/") {
            content {
                includeGroup("io.papermc.paper")
                includeGroup("io.papermc")
                includeGroupAndSubgroups("com.velocitypowered")
                includeGroup("com.mojang")
                includeGroup("net.md-5")
                includeGroupAndSubgroups("net.kyori")
            }
        }
        maven("https://repo.extendedclip.com/releases/") {
            content { includeGroup("me.clip") }
        }
        maven("https://jitpack.io") {
            content { includeGroup("com.github.MilkBowl") }
        }
    }
}

rootProject.name = "OkoChat"
val okochatPrefix = rootProject.name.lowercase()

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

sequenceOf(
    "api",
    "core",

    "bridge-paper",
    "bridge-protocol",

    "integration",
    "integration-luckperms",
    "integration-placeholderapi",
    "integration-vault",

    "platform-velocity",

    "legacy"
).forEach {
    include("$okochatPrefix-$it")
    project(":$okochatPrefix-$it").projectDir = file(it)
}
