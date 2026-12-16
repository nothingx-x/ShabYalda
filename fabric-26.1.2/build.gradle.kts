plugins {
    id("java")
    `maven-publish`
    id("net.fabricmc.fabric-loom") version ("1.19-SNAPSHOT")
}

evaluationDependsOn(":core")
group = "xyz.nothing.shabyalda"
version = "${project.property("version").toString()}+mc${project.property("minecraft_version")}"
base.archivesName = "shab-yalda-fabric"

repositories {

}

loom {
    splitEnvironmentSourceSets()

    mods {
        register("shab-yalda") {
            sourceSet(sourceSets.main.get())
            sourceSet(sourceSets.getByName("client"))
        }
    }
}

sourceSets {
    main {
        resources {
            srcDir(rootProject.file("common-26.1.2/src/main/resources"))
        }
        java {
            srcDir(rootProject.file("common-26.1.2/src/main/java"))
        }
    }
}

fabricApi {
    configureDataGeneration {
        client = true
        modId = "shab-yalda"
    }
}

dependencies {
    // To change the versions see the gradle.properties file
    minecraft("com.mojang:minecraft:${project.property("minecraft_version")}")
    implementation("net.fabricmc:fabric-loader:${project.property("loader_version")}")

    // Fabric API. This is technically optional, but you probably want it anyway.
    implementation("net.fabricmc.fabric-api:fabric-api:${project.property("fabric_api_version")}")

    implementation(project(":core"))
}

tasks.processResources {
    val version = version
    inputs.property("version", version)

    filesMatching("fabric.mod.json") {
        expand("version" to version)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 25
}

java {
    // Loom will automatically attach sourcesJar to a RemapSourcesJar task and to the "build" task
    // if it is present.
    // If you remove this line, sources will not be generated.
    withSourcesJar()

    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks.jar {
    val projectName = project.name
    inputs.property("projectName", projectName)

    from(project(":core").sourceSets.main.get().output) {
    }

    from("../LICENSE") {

    }
}

// configure the maven publication
publishing {
    publications {
        register<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }

    // See https://docs.gradle.org/current/userguide/publishing_maven.html for information on how to set up publishing.
    repositories {
        // Add repositories to publish to here.
        // Notice: This block does NOT have the same function as the block in the top level.
        // The repositories here will be used for publishing your artifact, not for
        // retrieving dependencies.
    }
}
