package io.moonlightdevelopment.moonlightmixin.mixins;

import com.hypixel.hytale.LateMain;
import com.hypixel.hytale.logger.HytaleLogger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.logging.Level;

@Mixin(LateMain.class)
public class InjectMixin {

  @Inject(
    method = "lateMain([Ljava/lang/String;)V",
    at = @At("HEAD"),
    remap = false
  )  private static void onMain(CallbackInfo ci) {
    final HytaleLogger logger = HytaleLogger.get("Moonlight");
    logger.at(Level.WARNING).log("Mixin Injected. Initializing Moonlight Mixin Platform...");
  }
}
