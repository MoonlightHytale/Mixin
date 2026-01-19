package io.moonlightdevelopment.moonlightmixin.mixin

import org.spongepowered.asm.service.IMixinServiceBootstrap

class MoonlightMixinBootstrap : IMixinServiceBootstrap {
  override fun getName(): String = "MoonlightMixin"

  override fun getServiceClassName(): String = "io.moonlightdevelopment.moonlightmixin.mixin.MoonlightMixinService"

  override fun bootstrap() {
    // No-op
  }
}
