package org.bread_experts_group.poc.environment

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationElement

interface Architecture {
    val name: String

    val operations: List<ArchitectureOperationElement>
}
