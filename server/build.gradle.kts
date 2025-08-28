plugins {
    id("org.springframework.boot") version "4.0.0-M2"
}

dependencies {
    implementation(project(":api"))
    implementation("org.springframework.boot:spring-boot-starter-web")
}