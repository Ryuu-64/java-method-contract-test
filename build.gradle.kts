plugins {
    id("java")
}

group = "top.ryuu64"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    implementation("com.github.Ryuu-64:java-method-contract-annotations:0.5.0")
    annotationProcessor("com.github.Ryuu-64:java-method-contract-annotations:0.5.0")
    annotationProcessor("com.github.Ryuu-64:java-method-contract-processor:0.5.0")

    testImplementation("com.github.Ryuu-64:java-method-contract-processor:0.5.0")

    // https://mvnrepository.com/artifact/com.google.testing.compile/compile-testing
    testImplementation("com.google.testing.compile:compile-testing:0.23.0")
    // https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter-engine
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.13.4")
    // https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter-api
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.13.4")
    // https://mvnrepository.com/artifact/org.junit.platform/junit-platform-launcher
    testImplementation("org.junit.platform:junit-platform-launcher:1.13.4")
}

tasks.test {
    useJUnitPlatform()
}
