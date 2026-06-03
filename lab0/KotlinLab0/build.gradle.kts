plugins {
    kotlin("jvm") version "2.0.21"
    application
}

group = "ru.lab"
version = "1.0.0"

kotlin {
    jvmToolchain(17)
}

application {
    mainClass.set("lab0.MainKt")
}
