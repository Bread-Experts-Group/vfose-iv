package org.bread_experts_group.poc.environment.jvm.operations

import org.bread_experts_group.poc.environment.jvm.operations.inputs.SignedByte
import org.bread_experts_group.poc.environment.jvm.operations.inputs.UnsignedByte
import org.bread_experts_group.poc.environment.jvm.operations.requirements.OpcodeMatches
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationElement
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationRequirement

object IncrementIntegerSlot : ArchitectureOperationElement.Store {
    override val requirements: List<ArchitectureOperationRequirement> = listOf(
        OpcodeMatches(0x84u)
    )
    override val inputs: List<ArchitectureOperationInput> = listOf(
        UnsignedByte,
        SignedByte
    )

    override fun toString(): String = "iinc"
}