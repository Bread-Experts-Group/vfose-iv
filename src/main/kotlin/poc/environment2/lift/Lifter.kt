package org.bread_experts_group.poc.environment2.lift

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment2.ir.IntermediateRepresentation

interface Lifter {
    fun process(input: DataInput): IntermediateRepresentation
}