package org.bread_experts_group.poc.environment

import org.bread_experts_group.poc.environment.operation.ArchitectureOperation

interface ExecutableElement {
    val simulation: Simulation
    val operations: List<ArchitectureOperation>
}