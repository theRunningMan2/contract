plugins {
	id("java")
	id("application")
	id("org.springframework.boot") version "3.4.0"
	id("io.spring.dependency-management") version "1.1.6"
	id("org.openapi.generator") version "7.14.0"
//	id("checkstyle"
}

/*
checkstyle {
	toolVersion = "10.12.4"
}
*/

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(23)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-security")
	implementation("org.springframework.boot:spring-boot-starter")
	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("org.springframework.boot:spring-boot-starter-validation")
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")

	implementation("org.springframework.boot:spring-boot-starter-oauth2-client")
	implementation("org.springframework.boot:spring-boot-starter-oauth2-resource-server")
	implementation("org.springframework.boot:spring-boot-starter-oauth2-authorization-server")
	implementation("io.jsonwebtoken:jjwt:0.13.0")
	implementation("org.springframework.security:spring-security-jwt:1.1.1.RELEASE")

    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.14")
	implementation("io.swagger.core.v3:swagger-annotations:2.2.40")
	compileOnly("org.projectlombok:lombok:1.18.36")
	annotationProcessor("org.projectlombok:lombok:1.18.36")

	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.springframework.security:spring-security-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	testCompileOnly("org.projectlombok:lombok:1.18.36")
	testAnnotationProcessor("org.projectlombok:lombok:1.18.36")
	//checkstyle "com.puppycrawl.tools:checkstyle:${checkstyle.toolVersion}"

	runtimeOnly("com.h2database:h2")
	testImplementation("com.h2database:h2")
}

/*
configurations.checkstyle {
	resolutionStrategy.capabilitiesResolution.withCapability("com.google.collections:google-collections") {
		select("com.google.guava:guava:0")
	}
}
*/

tasks.withType<Test>().configureEach {
	useJUnitPlatform()
}

tasks.compileJava {
	dependsOn(tasks.openApiGenerate)
}

sourceSets.getByName("main").java.srcDirs(layout.buildDirectory.dir("/generate-resources/main/src/main/java"))

openApiGenerate {
	generatorName.set("spring") // Specify the target language/generator
//	outputDir.set("$layout.buildDirectory")
	inputSpec.set("$rootDir/src/main/resources/open-api/contract-blocking.yml") // Path to your OpenAPI spec
	ignoreFileOverride.set("$rootDir/src/main/resources/open-api/.openapi-generator-ignore")
	apiPackage.set("com.home.gulov.contract.generated") // Package for API classes
	invokerPackage.set("com.home.gulov.contract.invoker")
	modelPackage.set("com.home.gulov.contract.generated.dto") // Package for model classes
	typeMappings.set(
		mapOf(
			"OffsetDateTime" to "java.time.LocalDateTime"
		)
	)
	configOptions.set(
		mapOf(
			"library" to "spring-boot",
			"openApiNullable" to "false",
//			"useJakartaEe" to "true",
			"useSpringBoot3" to "true",
			"interfaceOnly" to "true"/*,
			"dateLibrary" to "java8"*/
		)
	)
}
