package com.example.fieldagentdirectory.data.local

import androidx.room.*
import com.example.fieldagentdirectory.data.remote.UserDto
import com.example.fieldagentdirectory.domain.model.Agent
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "agents")
data class AgentEntity(
    @PrimaryKey val id: Int,
    val firstName: String,
    val lastName: String,
    val image: String,
    val jobTitle: String,
    val email: String,
    val phone: String,
    val university: String,
    val companyName: String,
    val department: String,
    val address: String, // Combined address string
    val bankIban: String,
    val cryptoWallet: String
)

fun AgentEntity.toDomain(): Agent {
    return Agent(
        id = this.id,
        firstName = this.firstName,
        lastName = this.lastName,
        imageUrl = this.image,
        jobTitle = this.jobTitle,
        email = this.email,
        phone = this.phone,
        university = this.university,
        companyName = this.companyName,
        department = this.department,
        address = this.address,
        bankIban = this.bankIban,
        cryptoWallet = this.cryptoWallet
    )
}

fun UserDto.toEntity(): AgentEntity {
    return AgentEntity(
        id = this.id,
        firstName = this.firstName,
        lastName = this.lastName,
        image = this.image,
        jobTitle = this.company.title,
        email = this.email,
        phone = this.phone,
        university = this.university,
        companyName = this.company.name,
        department = this.company.department,
        address = "${this.address.address}, ${this.address.city}, ${this.address.state}",
        bankIban = this.bank.iban,
        cryptoWallet = this.crypto.wallet
    )
}
// Crucial for Paging 3 Caching logic
@Entity(tableName = "remote_keys")
data class RemoteKeys(
    @PrimaryKey val repoId: Int,
    val prevKey: Int?,
    val nextKey: Int?
)

@Dao
interface AgentDao {
    @Query("SELECT * FROM agents")
    fun getPagingSource(): androidx.paging.PagingSource<Int, AgentEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(users: List<AgentEntity>)

    @Query("DELETE FROM agents")
    suspend fun clearAll()

    @Query("SELECT * FROM agents WHERE id = :agentId")
    fun getAgent(agentId: Int): Flow<AgentEntity?>
}

@Dao
interface RemoteKeysDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(remoteKey: List<RemoteKeys>)

    @Query("SELECT * FROM remote_keys WHERE repoId = :repoId")
    suspend fun remoteKeysRepoId(repoId: Int): RemoteKeys?

    @Query("DELETE FROM remote_keys")
    suspend fun clearRemoteKeys()
}

@Database(entities = [AgentEntity::class, RemoteKeys::class], version = 1, exportSchema = false)
abstract class AgentDatabase : RoomDatabase() {
    abstract fun agentDao(): AgentDao
    abstract fun remoteKeysDao(): RemoteKeysDao
}