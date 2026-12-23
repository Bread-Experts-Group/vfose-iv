package org.bread_experts_group.poc.environment

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput

interface Environment {
    val name: String

    val architecture: Architecture

    fun newSimulation(): Simulation
}