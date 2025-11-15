plugins {
    kotlin("jvm") version "2.0.20"
}

repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    implementation("com.github.0xf4b1:beatport-kt:b45a0064d3")
    implementation("com.github.0xf4b1:tidal-kt:v0.3.1")
    implementation("com.github.0xf4b1:spotify-kt:275f290e64")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}