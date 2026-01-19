package io.moonlightdevelopment.moonlightmixin.mixin

import org.spongepowered.asm.launch.platform.IMixinPlatformServiceAgent
import org.spongepowered.asm.launch.platform.MixinPlatformAgentAbstract
import org.spongepowered.asm.launch.platform.container.IContainerHandle
import org.spongepowered.asm.util.Constants

class MoonlightMixinPlatform : MixinPlatformAgentAbstract(), IMixinPlatformServiceAgent {

  override fun init() {
    // No-op
  }

  override fun getSideName(): String = Constants.SIDE_SERVER

  override fun getMixinContainers(): Collection<IContainerHandle> = emptyList()
}
