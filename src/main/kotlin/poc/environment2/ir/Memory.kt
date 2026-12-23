package org.bread_experts_group.poc.environment2.ir

sealed interface Memory {
    val name: String

    data class FixedSize(
        override val name: String,
        val width: ULong?
    ) : Memory

    /**
     * Memory can be written and read into this block of memory. The [IntermediateRepresentation] keeps track
     * of what's in use.
     * TODO: Absolute addressable (x86) and non-addressable (JVM) stacks
     */
    data class Stack(
        override val name: String
    ) : Memory
}