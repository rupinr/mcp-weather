plugins {
	java
	id("org.springframework.boot") version "4.0.3"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.rupin"
version = "0.0.1-SNAPSHOT"
description = "Demo project for Spring Boot"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(25)
	}
}

repositories {
	mavenCentral()
}

extra["springAiVersion"] = "2.0.0-M2"

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-webclient")
	implementation("com.github.javafaker:javafaker:1.0.2") {
		exclude(group = "org.yaml", module = "snakeyaml")
	}
	implementation("org.springframework.ai:spring-ai-starter-mcp-server")
	implementation("org.yaml:snakeyaml:2.5")
	testImplementation("org.springframework.boot:spring-boot-starter-webclient-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

dependencyManagement {
	imports {
		mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}
