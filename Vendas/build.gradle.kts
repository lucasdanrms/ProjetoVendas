plugins {
    kotlin("jvm") version "2.1.10"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("org.jetbrains.exposed:exposed-core:0.52.0")
    implementation("org.jetbrains.exposed:exposed-dao:0.52.0")
    implementation("org.jetbrains.exposed:exposed-jdbc:0.52.0")
    implementation("mysql:mysql-connector-java:8.0.33")
    testImplementation(kotlin("test"))
    implementation("org.slf4j:slf4j-api:2.0.12")
    implementation("org.slf4j:slf4j-nop:2.0.12")

}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(20)
}