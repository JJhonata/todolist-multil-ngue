plugins {
    kotlin("multiplatform") version "2.0.0"
}

group = "com.todolist"
version = "1.0.0"

repositories {
    mavenCentral()
}

kotlin {
    js {
        browser()
        binaries.executable()
    }
}

dependencies {
}
