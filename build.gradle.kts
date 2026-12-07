import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.bundling.Jar
import org.gradle.jvm.toolchain.JavaLanguageVersion

// ---------------------------------------------------------------------------
// NightPlugins monorepo conventions.
// Dependency tree (acyclic):
//   nightcore -> coinsengine -> economybridge -> excellentcrates
//                                              -> excellentshop
// ---------------------------------------------------------------------------

subprojects {
    // Project versions / groups per module (single source of truth)
    version = when {
        path.startsWith(":nightcore") -> "2.7.15"
        path == ":coinsengine" -> "2.5.0"
        path == ":economybridge" -> "1.2.1"
        path == ":excellentcrates" -> "6.3.3"
        path == ":excellentshop" -> "4.19.0"
        else -> "1.0.0"
    }
    group = when {
        path.startsWith(":nightcore") -> "su.nightexpress.nightcore"
        path == ":coinsengine" -> "su.nightexpress.coinsengine"
        path == ":economybridge" -> "su.nightexpress.economybridge"
        path == ":excellentcrates" -> "su.nightexpress.excellentcrates"
        path == ":excellentshop" -> "su.nightexpress.excellentshop"
        else -> "su.nightexpress"
    }

    plugins.withId("org.gradle.java-library") {
        extensions.configure<JavaPluginExtension> {
            toolchain {
                languageVersion.set(JavaLanguageVersion.of(25))
            }
        }
        dependencies {
            // String-based: the java-library accessors only exist in each subproject's own script
            add("compileOnly", "org.jetbrains:annotations:24.0.0")
        }
    }

    // paper-api is the single Minecraft API for the whole tree. Some legacy
    // dependencies (e.g. VaultAPI) drag in an ancient org.bukkit:bukkit that
    // provides the same Gradle capability as paper-api - always pick paper-api.
    configurations.configureEach {
        resolutionStrategy.capabilitiesResolution {
            withCapability("org.bukkit:bukkit") {
                select("io.papermc.paper:paper-api:26.1.2.build.+")
            }
        }
    }

    repositories {
        mavenCentral()
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://maven.enginehub.org/repo/")
        maven("https://libraries.minecraft.net/")
        maven("https://repo.extendedclip.com/content/repositories/placeholderapi/")
        maven("https://repo.opencollab.dev/maven-snapshots/")
        maven("https://jitpack.io")
        maven("https://repo.codemc.io/repository/maven-public/")
        maven("https://repo.codemc.io/repository/maven-releases/")
        maven("https://repo.rosewooddev.io/repository/public/")
        maven("https://nexus.bencodez.com/repository/maven-public/")
        maven("https://repo.magmaguy.com/releases")
        maven("https://repo.nexomc.com/releases")
        maven("https://repo.oraxen.com/releases")
        maven("https://nexus.phoenixdevt.fr/repository/maven-public/")
        maven("https://repo.triumphteam.dev/snapshots")
        maven("https://repo.techscode.com/repository/techscode-apis/")
        maven("https://repo.william278.net/releases")
        maven("https://repo.nightexpressdev.com/releases")
    }

    tasks.withType<ProcessResources>().configureEach {
        // Capture the version string at configuration time (configuration-cache safe:
        // referencing the project from a CopySpec action would fail at execution).
        val pv = version.toString()
        inputs.property("projectVersion", pv)
        filesMatching(listOf("plugin.yml", "paper-plugin.yml")) {
            expand("projectVersion" to pv)
        }
    }
}

// ---------------------------------------------------------------------------
// Final output: exactly the five plugin jars, collected into target/jars/
// ---------------------------------------------------------------------------

val cleanFinalJars = tasks.register<Delete>("cleanFinalJars") {
    delete(layout.projectDirectory.dir("target/jars"))
}

val collectJars = tasks.register<Copy>("collectJars") {
    group = "build"
    description = "Builds everything and collects the five final plugin jars into target/jars/"

    dependsOn(
        ":nightcore:jar",
        ":excellentcrates:jar",
        ":economybridge:jar",
        ":coinsengine:jar",
        ":excellentshop:jar",
        cleanFinalJars,
    )

    from("nightcore/build/libs/nightcore-2.7.15.jar")
    from("excellentcrates/build/libs/excellentcrates-6.3.3.jar")
    from("economybridge/build/libs/economy-bridge-1.2.1.jar")
    from("coinsengine/build/libs/coinsengine-2.5.0.jar")
    from("excellentshop/build/libs/excellentshop-4.19.0.jar")
    into(layout.projectDirectory.dir("target/jars"))
}

tasks.register("buildAll") {
    group = "build"
    description = "Alias for collectJars"
    dependsOn(collectJars)
}
