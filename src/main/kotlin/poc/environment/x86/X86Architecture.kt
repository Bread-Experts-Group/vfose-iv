package org.bread_experts_group.poc.environment.x86

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment.Architecture
import org.bread_experts_group.poc.environment.ExecutableElement
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationElement

object X86Architecture : Architecture {
    override val name: String = "x86"

    override val operations: List<ArchitectureOperationElement> = listOf()
}