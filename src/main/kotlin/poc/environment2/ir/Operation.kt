package org.bread_experts_group.poc.environment2.ir

sealed interface Operation {
    data class Read(val into: ResolvableOperand, val from: Memory) : Operation
    data class Write(val into: Memory, val from: ResolvableOperand) : Operation

    sealed interface Extend : Operation {
        data class Sign(val into: ResolvableOperand, val from: ResolvableOperand) : Extend {
            init {
                if (into.width <= from.width) throw IllegalArgumentException("Cannot extend into smaller or same space")
            }

            override fun toString(): String = "Operand Extension (Copy Sign): $into < $from"
        }
    }

    sealed interface Add : Operation {
        data class TwosComplementTruncated(val into: ResolvableOperand, val addend1: ResolvableOperand, val addend2: ResolvableOperand) : Operation {
            override fun toString(): String = "Add (Twos Complement, Truncating): $into < $addend1 + $addend2"

            init {
                if (addend1.width != addend2.width) throw IllegalArgumentException("Operand size mismatch")
            }
        }
    }

    data class Jump(val target: Operation?) : Operation
}