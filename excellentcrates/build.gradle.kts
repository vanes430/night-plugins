import org.gradle.api.tasks.bundling.Jar

plugins {
    id("org.gradle.java-library")
}

dependencies {
    compileOnly(project(":nightcore"))
    compileOnly(project(":economybridge"))
    compileOnly(libs.paper.api)
    compileOnly(libs.packetevents)
    compileOnly(libs.placeholderapi)
}

tasks.withType<Jar>().configureEach {
    archiveBaseName.set("excellentcrates")
}
