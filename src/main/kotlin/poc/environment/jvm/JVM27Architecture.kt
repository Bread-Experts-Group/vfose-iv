package org.bread_experts_group.poc.environment.jvm

import org.bread_experts_group.poc.environment.Architecture
import org.bread_experts_group.poc.environment.jvm.operations.Goto
import org.bread_experts_group.poc.environment.jvm.operations.LoadConstant0
import org.bread_experts_group.poc.environment.jvm.operations.IncrementIntegerSlot
import org.bread_experts_group.poc.environment.jvm.operations.StoreIntegerSlot0
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationElement

object JVM27Architecture : Architecture {
    override val name: String = "Java Virtual Machine, Java SE 27"

    override val operations: List<ArchitectureOperationElement> = listOf(
        LoadConstant0,
        StoreIntegerSlot0,
        IncrementIntegerSlot,
        Goto
    )
}