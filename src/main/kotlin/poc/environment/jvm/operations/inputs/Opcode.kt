package org.bread_experts_group.poc.environment.jvm.operations.inputs

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInputData

object Opcode : ArchitectureOperationInput, JVMOperationInput.Code {
    class Impl(val opcode: UByte) : ArchitectureOperationInputData {
        override val input: ArchitectureOperationInput = this@Opcode
    }

    override fun parse(input: DataInput): ArchitectureOperationInputData = Impl(input.readUByte())
}