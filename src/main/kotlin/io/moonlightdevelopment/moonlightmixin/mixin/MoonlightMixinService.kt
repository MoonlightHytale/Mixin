package io.moonlightdevelopment.moonlightmixin.mixin

import io.moonlightdevelopment.moonlightmixin.Bootstrapper
import org.spongepowered.asm.launch.platform.container.ContainerHandleURI
import org.spongepowered.asm.launch.platform.container.IContainerHandle
import org.spongepowered.asm.mixin.MixinEnvironment
import org.spongepowered.asm.mixin.transformer.IMixinTransformer
import org.spongepowered.asm.mixin.transformer.IMixinTransformerFactory
import org.spongepowered.asm.service.IClassBytecodeProvider
import org.spongepowered.asm.service.IClassProvider
import org.spongepowered.asm.service.IClassTracker
import org.spongepowered.asm.service.IMixinAuditTrail
import org.spongepowered.asm.service.IMixinInternal
import org.spongepowered.asm.service.ITransformerProvider
import org.spongepowered.asm.service.MixinServiceAbstract
import org.spongepowered.asm.util.IConsumer
import java.io.InputStream

class MoonlightMixinService : MixinServiceAbstract() {
  override fun getName(): String = "MoonlightMixin"

  override fun isValid(): Boolean = true

  override fun getClassProvider(): IClassProvider = MoonlightMixinClassProvider()

  override fun getBytecodeProvider(): IClassBytecodeProvider = MoonlightMixinBytecodeProvider()

  override fun getTransformerProvider(): ITransformerProvider? = null

  override fun getClassTracker(): IClassTracker? = null

  override fun getAuditTrail(): IMixinAuditTrail? = null

  override fun getPlatformAgents(): Collection<String> =
    listOf("io.moonlightdevelopment.moonlightmixin.mixin.MoonlightMixinPlatform")

  override fun getPrimaryContainer(): IContainerHandle =
    ContainerHandleURI(this::class.java.protectionDomain.codeSource.location.toURI())

  override fun getResourceAsStream(name: String): InputStream = Bootstrapper.get().findResourceAsStream(name)

  override fun wire(phase: MixinEnvironment.Phase, phaseConsumer: IConsumer<MixinEnvironment.Phase>) {
    super.wire(phase, phaseConsumer)
    MoonlightMixinService.phaseConsumer = phaseConsumer
  }

  override fun offer(internal: IMixinInternal?) {
    if (internal is IMixinTransformerFactory) {
      transformer = internal.createTransformer()
    }
  }

  companion object {
    var phaseConsumer: IConsumer<MixinEnvironment.Phase>? = null

    var transformer: IMixinTransformer? = null

    fun changePhase(phase: MixinEnvironment.Phase) {
      phaseConsumer?.accept(phase)
    }
  }
}
