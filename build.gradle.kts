plugins {
    kotlin("jvm") version "2.4.20" apply false
}

allprojects {
    group = "lineage.px"
    version = "2.0.0"

    repositories {
        maven("https://repo.papermc.io/repository/maven-public/")
        mavenCentral()
    }
}
