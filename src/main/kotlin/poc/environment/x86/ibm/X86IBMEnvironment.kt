package org.bread_experts_group.poc.environment.x86.ibm

import org.bread_experts_group.bread_systems_library.generic.io.input.DataInput
import org.bread_experts_group.poc.environment.Architecture
import org.bread_experts_group.poc.environment.Environment
import org.bread_experts_group.poc.environment.ExecutableElement
import org.bread_experts_group.poc.environment.Simulation
import org.bread_experts_group.poc.environment.x86.X86Architecture

object X86IBMEnvironment : Environment {
    override val name: String = "x86 (16-bit), IBM PC-like"

    override val architecture: Architecture = X86Architecture

    override fun newSimulation(): Simulation {
        TODO("Not yet implemented")
    }
}