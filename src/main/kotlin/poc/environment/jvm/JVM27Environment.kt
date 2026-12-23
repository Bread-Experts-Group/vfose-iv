package org.bread_experts_group.poc.environment.jvm

import org.bread_experts_group.poc.environment.Architecture
import org.bread_experts_group.poc.environment.Environment
import org.bread_experts_group.poc.environment.Simulation

object JVM27Environment : Environment {
    override val architecture: Architecture = JVM27Architecture
    override val name: String
        get() = architecture.name

    override fun newSimulation(): Simulation = JVM27Simulation(this)
}