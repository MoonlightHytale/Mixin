import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.gradle.kotlin.dsl.withType

plugins {
  alias(libs.plugins.kotlin.jvm)
  alias(libs.plugins.shadow)
  alias(libs.plugins.runhytale)
}

group = "io.moonlightdevelopment"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

tasks.withType<ShadowJar> {
  exclude("META-INF/services/cpw.**")
  exclude("META-INF/services/org.spongepowered.tools.obfuscation.service.IObfuscationService")
  exclude("about.html", "fabric.mod.json", "LICENSE.txt", "LICENSE_MixinExtras")
  exclude("META-INF/maven/**")
  exclude("com/google/gson/**")

  mergeServiceFiles()
}

dependencies {
  compileOnly(files("C:\\Hytale\\2026.01.13-dcad8778f\\Server\\HytaleServer.jar"))
  implementation(libs.mixin)
  implementation(libs.asm)
  implementation(libs.mixin.extras)
}

hytaleRun {
  asEarlyPlugin = true
  enableEarlyPluginLoading = true
}

configure<SourceSetContainer> {
  named("main") {
    java.srcDir("src/main/kotlin")
  }
}
