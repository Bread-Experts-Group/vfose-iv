package org.bread_experts_group.poc.environment.operation

class ArchitectureOperation(
    val element: ArchitectureOperationElement,
    val inputs: List<ArchitectureOperationInputData>
) {
    override fun toString(): String = "$element < $inputs"
}