plugins {
    id("java")
    id ("maven-publish")
    id ("net.neoforged.moddev") version ("2.0.150")
}

evaluationDependsOn(":core")

group = "xyz.nothing.yaldaitems"
version = "${project.property("mod_version").toString()}+${project.property("minecraft_version")}"
base.archivesName = "yalda-items-neoforge"

repositories {
    mavenCentral()
}


sourceSets {
    main {
        resources {
            srcDir(rootProject.file("common-26.1.2/src/main/resources"))
        }
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation(project(":core"))
}

java.toolchain.languageVersion = JavaLanguageVersion.of(25)
neoForge {
    version = project.property("neo_version").toString()
}

val minecraftVersion = project.property("minecraft_version").toString()
val minecraftVersionRange = project.property("minecraft_version_range").toString()
val neoVersion = project.property("neo_version").toString()
val modId = project.property("mod_id").toString()
val modName = project.property("mod_name").toString()
val modLicense = project.property("mod_license").toString()
val modVersion = project.property("mod_version").toString()

val generateModMetadata = tasks.register<ProcessResources>("generateModMetadata") {
    val replaceProperties = mapOf(
        "minecraft_version"       to minecraftVersion,
        "minecraft_version_range" to minecraftVersionRange,
        "neo_version"             to neoVersion,
        "mod_id"                  to modId,
        "mod_name"                to modName,
        "mod_license"             to modLicense,
        "mod_version"             to modVersion,
    )
    inputs.properties(replaceProperties)
    expand(replaceProperties)
    from("src/main/templates")
    into("build/generated/sources/modMetadata")
}

sourceSets.main.get().resources.srcDir(generateModMetadata)
neoForge.ideSyncTask(generateModMetadata)

tasks.jar {
    val projectName = project.name
    inputs.property("projectName", projectName)

    from(project(":core").sourceSets.main.get().output) {
    }

    from("../LICENSE") {

    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 25
    options.encoding = "UTF-8"
}

tasks.test {
    useJUnitPlatform()
}