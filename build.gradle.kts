plugins {
    `java-library`
    `maven-publish` // so JitPack can publish it for both Gradle (Velocity) and Maven (Paper) consumers
}

group = property("group") as String
version = property("version") as String

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
    withSourcesJar()
}

repositories {
    mavenCentral()
}

fun v(name: String) = property(name) as String

dependencies {
    // Provided by every target platform at runtime — never shaded into consumers.
    compileOnly("net.kyori:adventure-api:${v("adventureVersion")}")
    compileOnly("net.kyori:adventure-text-minimessage:${v("adventureVersion")}")
    compileOnly("org.yaml:snakeyaml:${v("snakeyamlVersion")}")

    testImplementation("net.kyori:adventure-api:${v("adventureVersion")}")
    testImplementation("net.kyori:adventure-text-minimessage:${v("adventureVersion")}")
    testImplementation("org.yaml:snakeyaml:${v("snakeyamlVersion")}")
    testImplementation("org.junit.jupiter:junit-jupiter:${v("junitVersion")}")
}

tasks {
    compileJava {
        options.encoding = "UTF-8"
        options.release.set(21)
    }
    test {
        useJUnitPlatform()
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
