package org.bread_experts_group.poc.environment.jvm.operations

import org.bread_experts_group.poc.environment.jvm.operations.requirements.OpcodeMatches
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationElement
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationRequirement

object LoadConstant0 : ArchitectureOperationElement.LoadConstant {
    override val requirements: List<ArchitectureOperationRequirement> = listOf(
        OpcodeMatches(0x03u)
    )
    override val inputs: List<ArchitectureOperationInput> = listOf()

    override fun toString(): String = "iconst_0"
}