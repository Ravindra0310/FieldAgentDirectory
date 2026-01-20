package com.example.fieldagentdirectory.domain.usecase

import com.example.fieldagentdirectory.domain.repository.AgentRepository
import javax.inject.Inject

class GetAgentsUseCase @Inject constructor(
    private val repository: AgentRepository
) {
    operator fun invoke() = repository.getPagedAgents()
}