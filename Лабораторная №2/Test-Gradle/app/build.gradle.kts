plugins {
    id("java")
    id("application")
    id("com.gradleup.shadow") version "9.3.2"
    
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

application {
    mainClass.set("org.example.Main") 
}

dependencies {
    
    implementation(project(":string-utils")) 
    
    implementation("org.slf4j:slf4j-api:2.0.9")
    implementation("ch.qos.logback:logback-classic:1.4.14")
    
    testImplementation(platform("org.junit:junit-bom:5.9.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

tasks.shadowJar { 
    manifest {     
    attributes(Pair("Main-Class", "org.example.Main")) 
    } 
}

abstract class PrintInfoTask : DefaultTask() { 
     
    @TaskAction 
    fun print() { 
    println("======================================") 
    println("This is my first user task!") 
    println("Project: ${project.name}") 
    println("Gradle version: ${project.gradle.gradleVersion}") 
    println("======================================") 
    } 
}

tasks.register<PrintInfoTask>("printInfo") {  
    group = "Custom" 
    description = "Prints project info"
     
} 

abstract class GenerateBuildPassportTask : DefaultTask() {

    @TaskAction
    fun generate() {
        val resDir = project.file("src/main/resources")
        if (!resDir.exists()) {
            resDir.mkdirs()
        }

        val passportFile = project.file("src/main/resources/build-passport.properties")
        
        val userName = System.getProperty("user.name")
        val osName = System.getProperty("os.name")
        val javaVersion = System.getProperty("java.version")
        val buildDate = "07-03-2026"
        val greeting = "Meow"

        passportFile.writeText("""
            build.user=$userName
            build.os=$osName
            build.java.version=$javaVersion
            build.date=$buildDate
            build.message=$greeting
        """.trimIndent())

        println("Build Passport Generated")
    }
}

tasks.register<GenerateBuildPassportTask>("generateBuildPassport") {
    group = "custom"
    description = "Generates a build-passport.properties file in resources"
}

tasks.named("processResources") {
    dependsOn("generateBuildPassport")
}

abstract class GenerateBuildInfoTask : DefaultTask() {

    @get:Input
    abstract val gitCommitHash: Property<String>

    @TaskAction
    fun generate() {
        val propsFile = project.file("src/main/resources/build-passport.properties")
        
        var buildNumber = 0
        if (propsFile.exists()) {
            val content = propsFile.readText()
            val match = Regex("""build\.number=(\d+)""").find(content)
            buildNumber = match?.groupValues?.get(1)?.toInt() ?: 0
        }

        buildNumber++


        val timestamp = System.currentTimeMillis().toString() 
        val user = System.getProperty("user.name") ?: "unknown"
        
        val newContent = """
            build.number=$buildNumber
            build.git.hash=${gitCommitHash.get()}
            build.timestamp=$timestamp
            build.user=$user
        """.trimIndent()

        propsFile.parentFile.mkdirs()
        propsFile.writeText(newContent)
        
        println("Build #$buildNumber generated")
    }
}

tasks.register<GenerateBuildInfoTask>("generateBuildInfo") {
    group = "Custom"
    val result = providers.exec {
        commandLine("git", "rev-parse", "--short", "HEAD")
        isIgnoreExitValue = true
    }.standardOutput.asText.getOrElse("no-git").trim()
    
    gitCommitHash.set(result)
}

tasks.named("processResources") {
    dependsOn("generateBuildInfo")
}