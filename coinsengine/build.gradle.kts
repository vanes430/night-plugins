import org.gradle.api.tasks.bundling.Jar

plugins {
    id("org.gradle.java-library")
}

dependencies {
    compileOnly(project(":nightcore"))
    compileOnly(libs.paper.api)
    compileOnly(libs.vault)
    compileOnly(libs.placeholderapi)
    compileOnly(libs.playerpoints.coins)
    compileOnly(libs.deluxecoinflip)
}

tasks.withType<Jar>().configureEach {
    archiveBaseName.set("coinsengine")
}
