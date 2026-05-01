// common-lib is a plain Java library — NOT a runnable Spring Boot app.
// We don't apply the Spring Boot plugin so it produces a normal jar
// (not a fat executable jar that other modules can't use as a dependency).

plugins {
    `java-library`
}

dependencies {
    val lombokVersion = rootProject.extra["lombokVersion"] as String

    api("com.fasterxml.jackson.core:jackson-annotations")
    api("jakarta.validation:jakarta.validation-api")
    api("org.springframework:spring-web")

    compileOnly("org.projectlombok:lombok:$lombokVersion")
    annotationProcessor("org.projectlombok:lombok:$lombokVersion")
}
