plugins {
    java
    application
    id("org.javamodularity.moduleplugin") version "2.1.0"
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "es.aalcfert.pr32"
version = "1.0.0"

repositories {
    mavenCentral()
}



java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

application {
    mainModule.set("es.aalcfert.pr32.carta")
    mainClass.set("es.aalcfert.pr32.carta.HelloApplication")
}

javafx {
    sdk = "C:\\JAVA\\JavaFX-SDK-25"
    modules = listOf("javafx.controls", "javafx.fxml")
}

tasks.jar {
    archiveBaseName.set("carta-component")
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testImplementation("org.testfx:testfx-core:4.0.18")
    testImplementation("org.testfx:testfx-junit5:4.0.18")
    testImplementation("org.hamcrest:hamcrest:2.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
}

tasks.test {
    useJUnitPlatform()

    jvmArgs(
        "--add-opens",
        "javafx.graphics/com.sun.javafx.application=ALL-UNNAMED,org.testfx",
        "--add-opens",
        "javafx.graphics/com.sun.javafx.scene=ALL-UNNAMED,org.testfx",
        "--add-opens",
        "javafx.graphics/com.sun.javafx.scene.traversal=ALL-UNNAMED,org.testfx",
        "--add-opens",
        "javafx.graphics/javafx.scene=ALL-UNNAMED,org.testfx",
        "--add-opens",
        "javafx.controls/com.sun.javafx.scene.control=ALL-UNNAMED,org.testfx",
        "--add-opens",
        "javafx.base/com.sun.javafx.event=ALL-UNNAMED,org.testfx"
    )
}


