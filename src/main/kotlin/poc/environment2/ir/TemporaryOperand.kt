package org.bread_experts_group.poc.environment2.ir

class TemporaryOperand(override val width: ULong) : ResolvableOperand {
    override fun toString(): String = "Temporary (${System.identityHashCode(this).toHexString()}, $width-bit)"
}