package com.example.fieldagentdirectory.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface AgentApi {
    @GET("users")
    suspend fun getUsers(
        @Query("limit") limit: Int,
        @Query("skip") skip: Int
    ): UsersResponse
}

data class UsersResponse(val users: List<UserDto>, val total: Int)

data class UserDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val image: String,
    val email: String,
    val phone: String,
    val university: String,
    val company: CompanyDto,
    val address: AddressDto,
    val bank: BankDto,
    val crypto: CryptoDto
)
data class CompanyDto(val title: String, val name: String, val department: String)
data class AddressDto(val address: String, val city: String, val state: String)
data class BankDto(val iban: String)
data class CryptoDto(val wallet: String)