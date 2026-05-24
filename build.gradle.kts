plugins {
    java
    `maven-publish`
    id("com.gradleup.shadow") version "9.0.0"
}

group = "com.github.relativobr"
version = "MODIFIED"

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    withSourcesJar()
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.release = 25
}

repositories {
    mavenCentral()
    mavenLocal()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://jitpack.io")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.1.2.build.+")
    compileOnly("com.github.slimefun:Slimefun:4.9-UNOFFICIAL")
    compileOnly("com.github.Slimefun.dough:dough-api:cb22e71335")
    compileOnly("org.projectlombok:lombok:1.18.38")
    annotationProcessor("org.projectlombok:lombok:1.18.38")
    implementation("com.google.code.findbugs:jsr305:3.0.2")
    implementation("org.springframework:spring-context:6.1.10")
    implementation("net.guizhanss:GuizhanLib:0.9.0")
}

tasks.shadowJar {
    archiveClassifier = ""
    relocate("io.github.bakedlibs.dough", "com.github.relativobr.supreme.libraries.dough")
    exclude("META-INF/**")
    minimize()
}

tasks.build {
    dependsOn(tasks.shadowJar)
}

tasks.processResources {
    filesMatching("plugin.yml") {
        expand(mapOf("project" to project))
    }
}
