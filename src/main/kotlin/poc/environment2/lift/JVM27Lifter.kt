package org.bread_experts_group.poc.environment2.lift

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment2.ir.ConstantOperand
import org.bread_experts_group.poc.environment2.ir.IntermediateRepresentation
import org.bread_experts_group.poc.environment2.ir.Memory
import org.bread_experts_group.poc.environment2.ir.Operation
import org.bread_experts_group.poc.environment2.ir.TemporaryOperand
import java.io.EOFException

object JVM27Lifter : Lifter {
    override fun process(input: DataInput): IntermediateRepresentation {
        val ir = IntermediateRepresentation()
        val stack = Memory.Stack("Operand Stack")
        val localVariables = mutableListOf<Memory.FixedSize>()
        while (true) {
            val opcode = try {
                input.readUByte().toInt()
            } catch (_: EOFException) {
                break
            }
            when (opcode) {
                in 0x02..0x8 -> {
                    ir.add(Operation.Write(stack, ConstantOperand.SignedInteger32(opcode - 3)))
                }

                0x10 -> {
                    val constant = ConstantOperand.SignedInteger32(input.readByte().toInt())
                    ir.add(Operation.Write(stack, constant))
                }

                in 0x1A..0x1D -> {
                    val slotIndex = opcode - 0x1A
                    var slot = localVariables.getOrNull(slotIndex)
                    if (slot == null) {
                        val newSlot = Memory.FixedSize("Local Variable #$slotIndex", 32u)
                        localVariables.add(slotIndex, newSlot)
                        slot = newSlot
                    }
                    val temp = TemporaryOperand(32u)
                    ir.add(Operation.Read(temp, slot))
                    ir.add(Operation.Write(stack, temp))
                }

                in 0x3B..0x3E -> {
                    val slotIndex = opcode - 0x3B
                    var slot = localVariables.getOrNull(slotIndex)
                    if (slot == null) {
                        val newSlot = Memory.FixedSize("Local Variable #$slotIndex", 32u)
                        localVariables.add(slotIndex, newSlot)
                        slot = newSlot
                    }
                    val temp = TemporaryOperand(32u)
                    ir.add(Operation.Read(temp, stack))
                    ir.add(Operation.Write(slot, temp))
                }

                0x84 -> {
                    val slotIndex = input.readUByte().toInt()
                    var slot = localVariables.getOrNull(slotIndex)
                    if (slot == null) {
                        val newSlot = Memory.FixedSize("Local Variable #$slotIndex", 32u)
                        localVariables.add(slotIndex, newSlot)
                        slot = newSlot
                    }
                    val constant = ConstantOperand.SignedInteger8(input.readByte())
                    val sum = TemporaryOperand(32u)
                    ir.add(Operation.Read(sum, slot))
                    val addend = TemporaryOperand(32u)
                    ir.add(Operation.Extend.Sign(addend, constant))
                    ir.add(Operation.Add.TwosComplementTruncated(sum, sum, addend))
                    ir.add(Operation.Write(slot, sum))
                }

                0xA2 -> {
                    val offset = input.readShort()
                    // if_icmpge
                    // if_icmpge succeeds if and only if value1 ≥ value2
                    // Execution then proceeds at that offset from the address of the opcode of this if_icmp<cond> instruction.
                }

                0xA7 -> {
                    val offset = input.readShort()
                    println(offset)
                    Operation.Jump(null)
                }

                0xB1 -> {
                    // return
                }

                else -> throw IllegalArgumentException("Unknown opcode 0x${opcode.toUByte().toHexString()}")
            }
        }
        return ir
    }
}