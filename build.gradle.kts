plugins {
    id("java")
    id("application")
}

group = "com.cajero"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(26)
    }
}

application {
    mainClass = "com.cajero.CajeroApp"
    applicationDefaultJvmArgs = listOf(
        "-Djdk.gtk.version=2",
        "-Dawt.toolkit.name=WLToolkit"
    )
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.formdev:flatlaf:3.6.2")
    implementation("org.xerial:sqlite-jdbc:3.49.1.0")
    implementation("org.jdbi:jdbi3-core:3.47.0")
    implementation("org.jdbi:jdbi3-sqlobject:3.47.0")

    testImplementation(platform("org.junit:junit-bom:5.11.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}
