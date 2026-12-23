package org.bread_experts_group.poc.environment.jvm.operations

import org.bread_experts_group.poc.environment.jvm.operations.inputs.SignedShort
import org.bread_experts_group.poc.environment.jvm.operations.requirements.OpcodeMatches
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationElement
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationRequirement

object Goto : ArchitectureOperationElement.Branch.Direct {
    override val requirements: List<ArchitectureOperationRequirement> = listOf(
        OpcodeMatches(0xA7u)
    )
    override val inputs: List<ArchitectureOperationInput> = listOf(SignedShort)

    override fun toString(): String = "goto"
}