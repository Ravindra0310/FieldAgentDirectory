package com.example.fieldagentdirectory.domain.repository


import androidx.paging.*
import androidx.room.withTransaction
import com.example.fieldagentdirectory.data.local.AgentDatabase
import com.example.fieldagentdirectory.data.local.AgentEntity
import com.example.fieldagentdirectory.data.local.RemoteKeys
import com.example.fieldagentdirectory.data.local.toEntity
import com.example.fieldagentdirectory.data.remote.AgentApi
import retrofit2.HttpException
import java.io.IOException

@OptIn(ExperimentalPagingApi::class)
class AgentRemoteMediator(
    private val api: AgentApi,
    private val db: AgentDatabase
) : RemoteMediator<Int, AgentEntity>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, AgentEntity>
    ): MediatorResult {
        return try {
            val page = when (loadType) {
                LoadType.REFRESH -> 0
                LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
                LoadType.APPEND -> {
                    val remoteKeys = getRemoteKeyForLastItem(state)
                    val nextKey = remoteKeys?.nextKey
                        ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                    nextKey
                }
            }

            val response = api.getUsers(limit = state.config.pageSize, skip = page)
            val users = response.users
            val endOfPaginationReached = users.isEmpty()

            db.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    db.remoteKeysDao().clearRemoteKeys()
                    db.agentDao().clearAll()
                }
                val prevKey = if (page == 0) null else page - state.config.pageSize
                val nextKey = if (endOfPaginationReached) null else page + state.config.pageSize

                val keys = users.map {
                    RemoteKeys(repoId = it.id, prevKey = prevKey, nextKey = nextKey)
                }
                val entities = users.map { it.toEntity() }

                db.remoteKeysDao().insertAll(keys)
                db.agentDao().insertAll(entities)
            }
            MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        } catch (exception: IOException) {
            MediatorResult.Error(exception)
        } catch (exception: HttpException) {
            MediatorResult.Error(exception)
        }
    }

    private suspend fun getRemoteKeyForLastItem(state: PagingState<Int, AgentEntity>): RemoteKeys? {
        return state.pages.lastOrNull { it.data.isNotEmpty() }?.data?.lastOrNull()
            ?.let { repo -> db.remoteKeysDao().remoteKeysRepoId(repo.id) }
    }

}