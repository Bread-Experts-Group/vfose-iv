@file:JvmName("A")

package org.bread_experts_group.poc

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.bread_systems_library.generic.io.input.ReadableChannelInput
import org.bread_experts_group.poc.environment.jvm.JVM27Environment
import org.bread_experts_group.poc.environment2.lift.JVM27Lifter
import java.io.FileNotFoundException
import java.lang.classfile.Attributes
import java.lang.classfile.ClassFile
import java.lang.reflect.AccessFlag
import java.nio.channels.Channels

@JvmName("assyTest")
fun assyTest() {
    var a = 0
    while (a < 10) a++
    val b = a
}

fun main() {
    val clazz = ClassLoader.getSystemClassLoader().loadClass("org.bread_experts_group.poc.A")
    val resourceName: String = clazz.getName().substring(clazz.getName().lastIndexOf('.') + 1) + ".class"

    val code = clazz.getResourceAsStream(resourceName).use { `is` ->
        if (`is` == null) {
            throw FileNotFoundException("Could not find class file for " + clazz.getName())
        }
        ClassFile.of().parse(`is`.readAllBytes())
            .methods()
            .first { it.flags().has(AccessFlag.STATIC) }
            .findAttribute(Attributes.code()).get().codeArray()
    }

    val ir = JVM27Lifter.process(
        ReadableChannelInput(
            Channels.newChannel(
                code.inputStream()
            )
        )
    )
    println(ir)
    println("=== optimized ===")
    ir.optimize()
    println(ir)
}