package org.bread_experts_group.poc.environment.jvm.operations.inputs

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInputData

object UnsignedByte : ArchitectureOperationInput, JVMOperationInput.Code {
    class Impl(val value: UByte) : ArchitectureOperationInputData {
        override val input: ArchitectureOperationInput = this@UnsignedByte
        override fun toString(): String = "u8($value / ${value.toHexString()})"
    }

    override fun parse(input: DataInput): ArchitectureOperationInputData = Impl(input.readUByte())
}