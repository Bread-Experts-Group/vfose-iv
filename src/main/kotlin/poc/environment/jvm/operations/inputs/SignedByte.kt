package org.bread_experts_group.poc.environment.jvm.operations.inputs

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInputData

object SignedByte : ArchitectureOperationInput, JVMOperationInput.Code {
    class Impl(val value: Byte) : ArchitectureOperationInputData {
        override val input: ArchitectureOperationInput = this@SignedByte
        override fun toString(): String = "i8($value / ${value.toHexString()})"
    }

    override fun parse(input: DataInput): ArchitectureOperationInputData = Impl(input.readByte())
}