plugins {
    java
}

group = "kr.marklab"
version = "1.0.0"

repositories {
    mavenCentral()

    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.2.build.+")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

tasks {
    compileJava {
        options.encoding = "UTF-8"
    }

    processResources {
        filteringCharset = "UTF-8"
    }
}

tasks.register<Copy>("copyPlugin") {

    dependsOn(tasks.jar)

    from(tasks.jar.get().archiveFile)

    into("C:/MC_Server/plugins")
}

tasks.build {
    finalizedBy("copyPlugin")
}