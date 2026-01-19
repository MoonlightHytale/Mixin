package io.moonlightdevelopment.moonlightmixin.mixin

import io.moonlightdevelopment.moonlightmixin.Bootstrapper
import org.objectweb.asm.ClassReader
import org.objectweb.asm.tree.ClassNode
import org.spongepowered.asm.service.IClassBytecodeProvider

class MoonlightMixinBytecodeProvider : IClassBytecodeProvider {
  override fun getClassNode(name: String): ClassNode = this.getClassNode(name, true)

  override fun getClassNode(name: String, runTransformers: Boolean): ClassNode =
    this.getClassNode(name, runTransformers, 0)

  override fun getClassNode(
    name: String, runTransformers: Boolean, readerFlags: Int
  ): ClassNode {
    val reader: ClassReader = this.getClassReader(name)
    val node: ClassNode = ClassNode()
    reader.accept(node, readerFlags)
    return node
  }

  private fun getClassReader(name: String): ClassReader {
    val inputStream = Bootstrapper.get().findResourceAsStream(name.replace('.', '/') + ".class")
    return ClassReader(inputStream)
  }
}
