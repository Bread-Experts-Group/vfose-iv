package org.bread_experts_group.poc.environment.jvm.operations.inputs

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInputData

sealed interface JVMOperationInput {
    interface LocalVariable
    interface Stack
    interface Class
    interface Code {
        fun parse(input: DataInput): ArchitectureOperationInputData
    }
}