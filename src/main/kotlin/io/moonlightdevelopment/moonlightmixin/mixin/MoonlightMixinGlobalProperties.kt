package io.moonlightdevelopment.moonlightmixin.mixin

import org.spongepowered.asm.service.IGlobalPropertyService
import org.spongepowered.asm.service.IPropertyKey

class MoonlightMixinGlobalProperties : IGlobalPropertyService {

  val keys: MutableMap<String, IPropertyKey> = mutableMapOf()
  val properties: MutableMap<IPropertyKey, Any?> = mutableMapOf()

  override fun resolveKey(name: String?): IPropertyKey? {
    require(!name.isNullOrBlank()) { "Property key name cannot be null or blank" }
    return this.keys.computeIfAbsent(name, ::MoonlightMixinKey)
  }

  override fun <T> getProperty(key: IPropertyKey?): T? {
    return this.properties[key] as T?
  }

  override fun setProperty(key: IPropertyKey, value: Any) {
    this.properties[key] = value
  }

  override fun <T : Any> getProperty(key: IPropertyKey, defaultValue: T): T {
    return this.properties.getOrDefault(key, defaultValue) as T
  }

  override fun getPropertyString(
    key: IPropertyKey, defaultValue: String
  ): String {
    return this.getProperty(key, defaultValue)
  }
}
