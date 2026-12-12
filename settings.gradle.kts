pluginManagement {
    repositories {
        mavenLocal()
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.kikugie.dev/snapshots")
        maven("https://maven.kikugie.dev/releases")
        maven("https://maven.parchmentmc.org")
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10-beta.3"
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

stonecutter {
    create(rootProject) {
        fun mc(version: String, vararg loaders: String) = loaders
            .forEach {
                if (it == "fabric" && sc.eval(version, ">=26.1")) {
                    version("$version-$it", version).buildscript = "build.fabric-unobf.gradle.kts"
                } else {
                    version("$version-$it", version).buildscript = "build.$it.gradle.kts"
                }
            }

        mc("26.4",   "fabric", "neoforge")
        mc("26.3",   "fabric", "neoforge")
        mc("26.2",   "fabric", "neoforge")
        mc("26.1",   "fabric", "neoforge")
        mc("1.21.11","fabric", "neoforge")
        mc("1.21.9", "fabric", "neoforge")
        mc("1.21.1", "fabric", "neoforge")
        mc("1.20.1", "fabric", "forge")

        vcsVersion = "1.20.1-fabric"
    }
}
