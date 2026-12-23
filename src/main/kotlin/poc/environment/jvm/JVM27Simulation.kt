package org.bread_experts_group.poc.environment.jvm

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment.Environment
import org.bread_experts_group.poc.environment.ExecutableElement
import org.bread_experts_group.poc.environment.Simulation
import org.bread_experts_group.poc.environment.jvm.JVM27Environment.architecture
import org.bread_experts_group.poc.environment.jvm.operations.inputs.JVMOperationInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperation
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInput
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationInputData
import java.io.EOFException

class JVM27Simulation(override val environment: Environment) : Simulation {
    var opcode: UByte = 0u

    override fun parse(input: DataInput): ExecutableElement {
//        val operations = mutableListOf<ArchitectureOperation>()

        val stack = mutableListOf<Any>()
        while (true) {
            opcode = try {
                input.readUByte()
            } catch (_: EOFException) {
                break
            }
            val operation = architecture.operations.filter {
                it.requirements.all { requirement -> requirement.passes(this) }
            }.let {
                if (it.isEmpty()) throw IllegalArgumentException("No matching operations for simulation state\n$this")
                if (it.size > 1) throw IllegalArgumentException("Operation to execute is ambiguous for simulation state\n$this")
                it[0]
            }
            val inputs = operation.inputs.map {
                when (it) {
                    is JVMOperationInput.Code -> it.parse(input)
                    is JVMOperationInput.Stack -> object : ArchitectureOperationInputData {
                        override val input: ArchitectureOperationInput = it
                    } // TODO : Determine stack type and reject if illegal
                    else -> throw IllegalArgumentException("Unknown input $it")
                }
            }
            println("$operation $inputs")
        }

        TODO("!")
//        val sim = this
//        return object : ExecutableElement {
//            override val simulation: Simulation = sim
//            override val operations: List<ArchitectureOperation> = operations
//
//            override fun toString(): String = "${environment.name} executable\n${operations.joinToString("\n")}"
//        }
    }

    override fun toString(): String = "${environment.name} simulation\nOpcode: 0x${opcode.toHexString()}"
}