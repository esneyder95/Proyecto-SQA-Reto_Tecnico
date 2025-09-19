plugins {
    id("java")
    id("net.serenity-bdd.serenity-gradle-plugin") version "4.0.46"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.seleniumhq.selenium:selenium-java:4.35.0")

    // Serenity 4.0.46 (COMPATIBLE con CucumberWithSerenity)
    implementation("net.serenity-bdd:serenity-core:4.0.46")
    implementation("net.serenity-bdd:serenity-junit5:4.0.46")
    implementation("net.serenity-bdd:serenity-screenplay:4.0.46")
    implementation("net.serenity-bdd:serenity-screenplay-webdriver:4.0.46")
    implementation("net.serenity-bdd:serenity-cucumber:4.0.46") // ¡IMPORTANTE! Usa serenity-cucumber (no cucumber7)
    //implementation("net.serenity-bdd:serenity-cucumber-jvm:4.0.46")
    implementation("net.serenity-bdd:serenity-assertions:4.0.46")
    implementation("net.serenity-bdd:serenity-single-page-report:4.0.46")

    // Otras dependencias
    implementation("org.apache.poi:poi-ooxml:5.4.1")
    implementation("com.aventstack:extentreports:5.1.2")

    testImplementation("net.serenity-bdd:serenity-ensure:4.0.46")
    testImplementation("org.slf4j:slf4j-simple:2.0.17")
    testImplementation("org.assertj:assertj-core:3.24.2")


    implementation("io.github.bonigarcia:webdrivermanager:6.3.2")

    runtimeOnly("org.jtwig:jtwig-core:5.87.0.RELEASE")
}

tasks.test {
    useJUnit()
}

serenity {
    reports = listOf("single-page-html")
}