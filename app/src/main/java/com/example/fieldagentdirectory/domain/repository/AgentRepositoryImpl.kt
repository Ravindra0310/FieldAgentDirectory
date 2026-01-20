package com.example.fieldagentdirectory.domain.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.fieldagentdirectory.data.local.AgentDatabase
import com.example.fieldagentdirectory.data.local.toDomain
import com.example.fieldagentdirectory.data.remote.AgentApi
import com.example.fieldagentdirectory.domain.model.Agent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AgentRepositoryImpl @Inject constructor(
    private val api: AgentApi,
    private val db: AgentDatabase
) : AgentRepository {

    @OptIn(ExperimentalPagingApi::class)
    override fun getPagedAgents(): Flow<PagingData<Agent>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            remoteMediator = AgentRemoteMediator(api, db),
            pagingSourceFactory = { db.agentDao().getPagingSource() }
        ).flow.map { pagingData ->
            pagingData.map { entity ->
                Agent(
                    entity.id,
                    entity.firstName,
                    entity.lastName,
                    entity.image,
                    entity.jobTitle,
                    entity.email,
                    entity.phone,
                    entity.university,
                    entity.companyName,
                    entity.department,
                    entity.address,
                    entity.bankIban,
                    entity.cryptoWallet
                )
            }
        }
    }

    override fun getAgentDetails(id: Int): Flow<Agent?> {
        return db.agentDao().getAgent(id).map { entity ->
            entity?.toDomain()
        }
    }
}