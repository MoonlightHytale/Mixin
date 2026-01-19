package io.moonlightdevelopment.moonlightmixin

import com.hypixel.hytale.logger.backend.HytaleLogManager
import com.hypixel.hytale.plugin.early.ClassTransformer
import io.moonlightdevelopment.moonlightmixin.mixin.MoonlightMixinBootstrap
import io.moonlightdevelopment.moonlightmixin.mixin.MoonlightMixinService
import org.spongepowered.asm.launch.MixinBootstrap
import org.spongepowered.asm.mixin.MixinEnvironment
import org.spongepowered.asm.mixin.Mixins
import java.nio.file.Path
import java.util.jar.JarFile
import kotlin.io.extension
import kotlin.io.path.Path

class MoonlightTransformer : ClassTransformer {

  init {
    Bootstrapper.bootstrap(MoonlightTransformer::class.java.classLoader, Thread.currentThread().contextClassLoader)
    System.setProperty("java.util.logging.manager", HytaleLogManager::class.qualifiedName!!)
    System.setProperty("mixin.bootstrapService", MoonlightMixinBootstrap::class.qualifiedName!!)
    System.setProperty("mixin.service", MoonlightMixinService::class.qualifiedName!!)

    val mixinFiles = scanEarlyPlugins(Path("./earlyplugins"))

    MixinBootstrap.init()
    MixinBootstrap.getPlatform().inject()
    Mixins.addConfiguration("moonlight.mixin.json", null)
    println("[Moonlight] MixinBootstrap initialized")

    mixinFiles.forEach {
      Mixins.addConfiguration(it, null)
      println("[Moonlight] Added mixin config: $it")
    }
  }

  private fun setupPluginClassLoader() {
    Bootstrapper.get().setupPluginClassLoader(Thread.currentThread().contextClassLoader)
    MoonlightMixinService.changePhase(MixinEnvironment.Phase.INIT)
    MoonlightMixinService.changePhase(MixinEnvironment.Phase.DEFAULT)
  }

  override fun transform(name: String, path: String, bytes: ByteArray): ByteArray? {
    if (Bootstrapper.get().pluginClassLoader == null) {
      setupPluginClassLoader()
    }
    return MoonlightMixinService.transformer?.transformClassBytes(name, name, bytes)
  }

  override fun priority(): Int = -100

  private fun scanEarlyPlugins(path: Path): List<String> {
    val manifests: MutableList<String> = mutableListOf()
    path.toFile().listFiles().forEach {
      if (it.isFile && it.extension == "jar") {
        val jar = JarFile(it)
        val entries = jar.entries().toList()
        entries.forEach { entry ->
          if (entry.name.contains("mixin") && entry.name.endsWith(".json")) {
            manifests.add(entry.name)
          }
        }
      }
    }
    return manifests
  }
}
