package io.moonlightdevelopment.moonlightmixin.mixin

import io.moonlightdevelopment.moonlightmixin.Bootstrapper
import org.spongepowered.asm.service.IClassProvider
import java.net.URL

class MoonlightMixinClassProvider : IClassProvider {
  override fun getClassPath(): Array<out URL> = arrayOf()

  override fun findClass(name: String): Class<*>? = Bootstrapper.get().determineClassLoader(name).loadClass(name)

  override fun findClass(name: String, initialize: Boolean): Class<*> =
    Class.forName(name, initialize, Bootstrapper.get().determineClassLoader(name))

  override fun findAgentClass(name: String, initialize: Boolean): Class<*> = this.findClass(name, initialize)
}
