rootProject.name = "yalda-items"
pluginManagement {

    repositories {
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net/")
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
include("core")
include("fabric-26.1.2")
include("fabric-26.3")
include("neoforge-26.1.2")