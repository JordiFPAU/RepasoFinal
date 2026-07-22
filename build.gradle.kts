plugins {
    java
    id("org.springframework.boot") version "4.1.0"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.taller3"
version = "0.0.1-SNAPSHOT"

extra["SpringAiVersion"] = "2.0.0"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.ai:spring-ai-starter-model-openai")

    implementation("org.springframework.ai:spring-ai-pdf-document-reader")
    implementation("org.springframework.ai:spring-ai-tika-document-reader")

    dependencies {
        implementation("org.springframework.ai:spring-ai-starter-model-transformers") {
            exclude(group = "ai.djl.pytorch", module = "pytorch-native-auto")
        }
        // Fuerza CPU, evita toda la cadena de DLLs de CUDA
        runtimeOnly("ai.djl.pytorch:pytorch-native-cpu:2.5.1:win-x86_64")
    }

    implementation("org.springframework.ai:spring-ai-starter-vector-store-qdrant")

    implementation("org.springframework.ai:spring-ai-starter-mcp-server-webmvc")

    runtimeOnly("org.springframework.boot:spring-boot-docker-compose")

    implementation("com.microsoft.onnxruntime:onnxruntime_gpu:1.26.0")
}
dependencyManagement {
    imports {
        mavenBom("org.springframework.ai:spring-ai-bom:${property("SpringAiVersion")}")
    }
}
tasks.withType<Test> {
    useJUnitPlatform()
}
