plugins {
    java
    id("com.diffplug.spotless") version "6.25.0"
    id("io.freefair.lombok") version "8.14.2"
}

group = "com.solvians"
version = "0.0.1-SNAPSHOT"
description = "certificate-feed-generator"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.slf4j:slf4j-simple:2.0.17")
    compileOnly("org.projectlombok:lombok")
    testImplementation("org.assertj:assertj-core:3.27.4")
    testImplementation("org.junit.jupiter:junit-jupiter:5.13.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
tasks.named<Test>("test") {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
    }
}
spotless.java {
    googleJavaFormat()
    targetExclude("build/**")
}
