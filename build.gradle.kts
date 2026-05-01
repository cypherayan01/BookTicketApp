// Root build script.
// We don't apply Spring Boot here — only in the modules that need it.
// `subprojects {}` configures every child module with shared defaults.

plugins {
    java
    id("org.springframework.boot") version "3.3.5" apply false
    id("io.spring.dependency-management") version "1.1.6" apply false
}

allprojects {
    group = "com.ayan.ticketing"
    version = "0.0.1-SNAPSHOT"

    repositories {
        mavenCentral()
    }

    // Shared dependency versions
    extra["mapstructVersion"] = "1.6.2"
    extra["lombokVersion"] = "1.18.34"
    extra["testcontainersVersion"] = "1.20.3"
    extra["springdocVersion"] = "2.6.0"
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "io.spring.dependency-management")

    // Use the Spring Boot BOM in every module so dependency versions stay aligned
    the<io.spring.gradle.dependencymanagement.dsl.DependencyManagementExtension>().apply {
        imports {
            mavenBom(org.springframework.boot.gradle.plugin.SpringBootPlugin.BOM_COORDINATES)
            mavenBom("org.springframework.cloud:spring-cloud-dependencies:2023.0.3")
        }
    }

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }

    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
        options.compilerArgs.add("-parameters") // needed for Spring + record DTOs
    }
}
