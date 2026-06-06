plugins {
    java
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

sourceSets {
    main {
        java {
            // 🔥 CRITICAL FIX: point to your actual DNYF engine source
            srcDirs("../src/main/java")
        }
    }
}

tasks.register<JavaExec>("dnyfPermGrant") {

    group = "dnyf"
    description = "Run DNYF Permission CLI"

    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("dnyf.cli.DnyfPermCLI")

    args = (project.findProperty("args") as String?)
        ?.split(" ")
        ?: emptyList()
}

tasks.test {
    useJUnitPlatform()
}
