plugins {
    kotlin("jvm") version "2.0.20"
    id("org.graalvm.buildtools.native") version "0.11.1"
}

repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    implementation("com.github.0xf4b1:beatport-kt:b45a0064d3")
    implementation("com.github.0xf4b1:tidal-kt:v0.3.1")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(22)
    }
}

graalvmNative {
    toolchainDetection.set(true)
    binaries {
        named("main") {
            imageName.set("beatporter")
            mainClass.set("com.tiefensuche.beatporter.MainKt")
            buildArgs.add("--enable-url-protocols=https")
        }
    }
}