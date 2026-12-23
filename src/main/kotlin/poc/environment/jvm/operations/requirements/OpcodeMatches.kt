package org.bread_experts_group.poc.environment.jvm.operations.requirements

import org.bread_experts_group.poc.environment.Simulation
import org.bread_experts_group.poc.environment.jvm.JVM27Simulation
import org.bread_experts_group.poc.environment.operation.ArchitectureOperationRequirement

class OpcodeMatches(val matches: UByte) : ArchitectureOperationRequirement {
    override fun passes(simulation: Simulation): Boolean = (simulation is JVM27Simulation) && simulation.opcode == matches
}