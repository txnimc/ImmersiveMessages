// This mod's own build logic, applied to every target after its build.<toolchain>.gradle.kts. The other build files
// (build.*.gradle.kts, buildSrc/, settings.gradle.kts, stonecutter.gradle.kts) belong to the template and are replaced
// by a template sync (dev/template.json), so anything only this mod needs goes here or in the gradle.properties files.
//
// Most dependencies on other mods need no code: list maven coordinates in versions/<target>/gradle.properties as
// deps.compile_mods (compile against), deps.dev_mods (present in runClient / runServer and the playtests) and
// deps.dev_mods_client (runClient only: client-only mods such as Sodium).
//
// Loader plugins have no typed accessors in this file, so name configurations as strings; `t` knows the right ones.

val t = extra["target"] as ModTarget

repositories {
    // TxniLib 2.0.0 is not published yet: its jars come from the sibling project's dist/ folder
    // (coordinates local:txnilib:<version>+<target>). Replace with the Modrinth coordinates once it is released.
    flatDir { dirs(rootProject.file("../txnilib/dist")) }
}

// Forge 1.20.1: Caxton (optional, client only) in dev runs only on request, see versions/1.20.1-forge/gradle.properties
if (t.loader == "forge" && (providers.gradleProperty("caxton").orNull == "true" || System.getenv("IM_CAXTON") == "1")) {
    t.optional("dev.caxton")?.let { dependencies.add("modRuntimeOnly", it) }
}

repositories {
    // TxniLib and the other ol1v3 mods (group dev.ol1v3)
    maven("https://maven.ol1v3.dev/releases") {
        name = "ol1v3"
        content { includeGroup("dev.ol1v3") }
    }
}
