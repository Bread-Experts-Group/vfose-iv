package org.bread_experts_group.poc.environment2.ir

sealed interface ConstantOperand : ResolvableOperand {
    data class SignedInteger8(val value: Byte) : ConstantOperand {
        override val width: ULong = 8u
    }

    data class SignedInteger32(val value: Int) : ConstantOperand {
        override val width: ULong = 32u
    }
}