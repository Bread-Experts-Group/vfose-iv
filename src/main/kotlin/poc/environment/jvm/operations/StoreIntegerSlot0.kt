package org.bread_experts_group.poc.environment.jvm.operations

import org.bread_experts_group.poc.environment.jvm.operations.inputs.StackInteger
import org.bread_experts_group.poc.environment.jvm.operations.requirements.OpcodeMatches
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationElement
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationRequirement

object StoreIntegerSlot0 : ArchitectureOperationElement.Store {
    override val requirements: List<ArchitectureOperationRequirement> = listOf(
        OpcodeMatches(0x3Bu)
    )
    override val inputs: List<ArchitectureOperationInput> = listOf(
        StackInteger
    )

    override fun toString(): String = "istore_0"
}