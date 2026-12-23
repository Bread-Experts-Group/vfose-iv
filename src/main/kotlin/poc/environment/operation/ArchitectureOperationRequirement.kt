package org.bread_experts_group.poc.environment.operation

import org.bread_experts_group.poc.environment.Simulation

interface ArchitectureOperationRequirement {
    fun passes(simulation: Simulation): Boolean
}