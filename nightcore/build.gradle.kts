import org.gradle.api.tasks.bundling.Jar

plugins {
    id("org.gradle.java-library")
}

// NightCore is a single project producing exactly one jar
// (former bridge/utils/paper/main modules merged into src/main/java).
dependencies {
    compileOnly(libs.paper.api)
    compileOnly(libs.datafixerupper)
    compileOnly(libs.hikari)
    compileOnly(libs.sqlite.jdbc)
    compileOnly(libs.fastutil)
    compileOnly(libs.vault)
    compileOnly(libs.placeholderapi)
    compileOnly(libs.luckperms)
    compileOnly(libs.floodgate)
}

tasks.withType<Jar>().configureEach {
    archiveBaseName.set("nightcore")
    archiveClassifier.set("")
}
