package org.bread_experts_group.poc.environment2.ir

class IntermediateRepresentation {
    private val operations = mutableListOf<Operation>()
    fun add(operation: Operation) {
        operations.add(operation)
    }

    fun optimize() {
        val useAreas = mutableMapOf<TemporaryOperand, IntRange>()
        val stacks = mutableMapOf<Memory.Stack, Pair<ULong, ULong>>()
        var index = 0
        fun updateStacks(memory: Memory, offset: ULong, read: Boolean) {
            if (memory !is Memory.Stack) return
            var (size, highest) = stacks[memory] ?: (0uL to 0uL)
            val newSize = size.let {
                if (read) {
                    val new = it - offset
                    if (new > it) throw IllegalArgumentException("Stack underflow")
                    new
                } else {
                    val new = it + offset
                    if (new < it) throw IllegalArgumentException("Stack overflow")
                    new
                }
            }
            if (newSize > highest) highest = newSize
            stacks[memory] = newSize to highest
        }

        fun updateTemporaryUse(operand: ResolvableOperand) {
            if (operand !is TemporaryOperand) return
            useAreas[operand] = useAreas[operand]?.first?.let { it..index } ?: index..index
        }

        val replaceable = mutableMapOf<ResolvableOperand, ConstantOperand>()
        val pass1Iterator = operations.listIterator()
        while (pass1Iterator.hasNext()) {
            when (val operation = pass1Iterator.next()) {
                is Operation.Read -> {
                    val replacement = replaceable[operation.into]
                    if (replacement != null || operation.into is ConstantOperand)
                        throw IllegalArgumentException("Illegal operand for read")
                }
                is Operation.Write -> {
                    val replacement = replaceable[operation.from]
                    if (replacement != null) pass1Iterator.set(Operation.Write(operation.into, replacement))
                }
                is Operation.Extend.Sign -> {
                    if (operation.from is ConstantOperand) {
                        val replacement = when (operation.from) {
                            is ConstantOperand.SignedInteger8 -> when (operation.into.width) {
                                32uL -> ConstantOperand.SignedInteger32(operation.from.value.toInt())
                                else -> null
                            }

                            is ConstantOperand.SignedInteger32 -> when (operation.into.width) {
                                else -> null
                            }
                        }
                        if (replacement != null) {
                            replaceable[operation.into] = replacement
                            pass1Iterator.remove()
                            continue
                        }
                    } else {
                        val replacement = replaceable[operation.into]
                        if (replacement != null) throw IllegalArgumentException("Illegal operand for extension")
                    }
                }

                is Operation.Add.TwosComplementTruncated -> {
                    val replacementSum = replaceable[operation.into]
                    if (replacementSum != null || operation.into is ConstantOperand)
                        throw IllegalArgumentException("Illegal operand for add")

                    val replacementAddend1 = replaceable[operation.addend1]
                    val replacementAddend2 = replaceable[operation.addend2]
                    if (replacementAddend1 != null || replacementAddend2 != null) pass1Iterator.set(
                        Operation.Add.TwosComplementTruncated(
                            operation.into,
                            replacementAddend1 ?: operation.addend1,
                            replacementAddend2 ?: operation.addend2
                        )
                    )
                }

                else -> TODO("Fill $operation")
            }
        }

        while (index <= operations.lastIndex) {
            when (val operation = operations[index]) {
                is Operation.Read -> {
                    updateStacks(operation.from, operation.into.width, true)
                    updateTemporaryUse(operation.into)
                }
                is Operation.Write -> {
                    updateStacks(operation.into, operation.from.width, false)
                    updateTemporaryUse(operation.from)
                }
                is Operation.Extend.Sign -> {
                    updateTemporaryUse(operation.into)
                    updateTemporaryUse(operation.from)
                }
                is Operation.Add.TwosComplementTruncated -> {
                    updateTemporaryUse(operation.into)
                    updateTemporaryUse(operation.addend1)
                    updateTemporaryUse(operation.addend2)
                }

                else -> TODO("Fill $operation")
            }
            index++
        }
        println("---*")
        println(stacks)
        operations.forEachIndexed { index, operation ->
            println("$operation ${useAreas.filterValues { index in it }.keys}")
        }
        println("---*")
    }

    override fun toString(): String = "IR\n${operations.joinToString("\n")}}"
}