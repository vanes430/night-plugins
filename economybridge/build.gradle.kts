import org.gradle.api.tasks.bundling.Jar

plugins {
    id("org.gradle.java-library")
}

dependencies {
    compileOnly(project(":nightcore"))
    compileOnly(project(":coinsengine"))
    compileOnly(libs.paper.api)
    compileOnly(libs.vault)
    compileOnly(libs.placeholderapi)
    compileOnly(libs.playerpoints)
    compileOnly(libs.votingplugin)
    compileOnly(libs.elitemobs)
    compileOnly(libs.magmacore)
    compileOnly(libs.ultraeconomy)
    compileOnly(libs.nexo)
    compileOnly(libs.oraxen)
    compileOnly(libs.itemsadder)
    compileOnly(libs.mythiclib)
    compileOnly(libs.score)
    compileOnly(libs.mmoitems)
}

tasks.withType<Jar>().configureEach {
    archiveBaseName.set("economy-bridge")
}
