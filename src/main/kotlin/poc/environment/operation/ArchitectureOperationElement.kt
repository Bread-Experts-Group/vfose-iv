package org.bread_experts_group.poc.environment.operation

sealed interface ArchitectureOperationElement {
    val requirements: List<ArchitectureOperationRequirement>
    val inputs: List<ArchitectureOperationInput>

    sealed interface Branch : ArchitectureOperationElement {
        interface Direct : Branch
    }

    interface LoadConstant : ArchitectureOperationElement
    interface Store : ArchitectureOperationElement
}