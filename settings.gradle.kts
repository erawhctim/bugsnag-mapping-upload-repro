pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        google()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)

    /**
     * These repositories are evaluated top-down when attempting to resolve dependencies. More
     * commonly-used repository URLs should live at the top, and less-commonly-used URLs should be
     * placed at the bottom.
     */
    repositories {
        mavenCentral()
        google()

        // Google maven URL differs from the dl.google.com URL (below)
        maven(url = "https://maven.google.com")
    }
}

plugins { id("com.gradle.develocity").version("3.18.2") }

develocity {
    buildScan {
        publishing.onlyIf { false } // only publish when explicitly requested by --scan
        termsOfUseUrl.set("https://gradle.com/help/legal-terms-of-use")
        termsOfUseAgree.set("yes")
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")


rootProject.name = "bugsnag-api-key-repro"
include("app")
