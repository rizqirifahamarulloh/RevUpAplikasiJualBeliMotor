pluginManagement {
    repositories {
        google() // Tambahkan baris ini
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google() // Tambahkan baris ini
        mavenCentral()
    }
}
rootProject.name = "RevUp"
include(":app")