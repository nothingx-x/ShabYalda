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

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java.toolchain.languageVersion = JavaLanguageVersion.of(25)
neoForge {
    version = project.property("neo_version").toString()
}

val minecraft_version = project.property("minecraft_version").toString()
val minecraft_version_range = project.property("minecraft_version_range").toString()
val neo_version = project.property("neo_version").toString()
val mod_id = project.property("mod_id").toString()
val mod_name = project.property("mod_name").toString()
val mod_license = project.property("mod_license").toString()
val mod_version = project.property("mod_version").toString()

val generateModMetadata = tasks.register<ProcessResources>("generateModMetadata") {
    val replaceProperties = mapOf(
        "minecraft_version"       to minecraft_version,
        "minecraft_version_range" to minecraft_version_range,
        "neo_version"             to neo_version,
        "mod_id"                  to mod_id,
        "mod_name"                to mod_name,
        "mod_license"             to mod_license,
        "mod_version"             to mod_version,
    )
    inputs.properties(replaceProperties)
    expand(replaceProperties)
    from("src/main/templates")
    into("build/generated/sources/modMetadata")
}

sourceSets.main.get().resources.srcDir(generateModMetadata)
neoForge.ideSyncTask(generateModMetadata)

tasks.withType<JavaCompile>().configureEach {
    options.release = 25
    options.encoding = "UTF-8"
}

tasks.test {
    useJUnitPlatform()
}