plugins {
    kotlin("jvm")
}

kotlin {
    jvmToolchain(25)
}

dependencies {
    implementation(project(":api"))
    compileOnly(libs.paper.api)
    compileOnly(libs.bettermodel)
    testImplementation(libs.paper.api)
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

tasks.processResources {
    val props = mapOf("version" to project.version)
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("paper-plugin.yml") { expand(props) }
}

// The API classes ship inside the plugin jar; Kotlin itself is downloaded by the plugin loader.
tasks.jar {
    from(project(":api").sourceSets.main.get().output)
}
