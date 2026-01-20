package com.example.fieldagentdirectory.domain.repository

import androidx.paging.PagingData
import com.example.fieldagentdirectory.domain.model.Agent
import kotlinx.coroutines.flow.Flow

interface AgentRepository {
    fun getPagedAgents(): Flow<PagingData<Agent>>

    fun getAgentDetails(id: Int): Flow<Agent?>
}