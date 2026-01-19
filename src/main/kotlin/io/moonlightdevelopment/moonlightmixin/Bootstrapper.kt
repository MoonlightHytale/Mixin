package io.moonlightdevelopment.moonlightmixin

import java.io.InputStream

class Bootstrapper private constructor(
  val earlyPluginLoaderClassLoader: ClassLoader, val hytaleClassLoader: ClassLoader
) {

  var pluginClassLoader: ClassLoader? = null
    private set

  fun findResourceAsStream(name: String): InputStream {
    return determineResourceLoader(name).getResourceAsStream(name)
  }

  fun determineClassLoader(name: String): ClassLoader {
    return this.determineResourceLoader(name.replace('.', '/') + ".class")
  }

  private fun determineResourceLoader(name: String): ClassLoader {
    if (this.pluginClassLoader != null && this.pluginClassLoader!!.getResource(name) != null) {
      return this.pluginClassLoader!!
    }
    if (this.earlyPluginLoaderClassLoader.getResource(name) != null) {
      return this.earlyPluginLoaderClassLoader
    }
    if (this.hytaleClassLoader.getResource(name) != null) {
      return this.hytaleClassLoader
    }
    throw IllegalArgumentException("Resource not found in either classloader: $name")
  }

  fun setupPluginClassLoader(contextClassLoader: ClassLoader) {
    this.pluginClassLoader = contextClassLoader
  }

  companion object {

    @Volatile
    private var instance: Bootstrapper? = null

    fun get(): Bootstrapper {
      return instance ?: error("Bootstrapper not initialized; call Bootstrapper.bootstrap() first")
    }

    fun bootstrap(early: ClassLoader, hytale: ClassLoader): Bootstrapper {
      return instance ?: synchronized(this) {
        instance ?: Bootstrapper(early, hytale).also { instance = it }
      }
    }
  }
}
