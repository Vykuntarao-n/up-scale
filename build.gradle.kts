plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    google()
    gradlePluginPortal()
    maven { url = uri("https://raw.githubusercontent.com/slok/algs4-mvn-repo/master/") }

}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("edu.princeton.cs.algs4:algs4:1.0")
}

tasks.test {
    useJUnitPlatform()
}