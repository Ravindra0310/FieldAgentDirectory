package com.example.fieldagentdirectory.domain.model

data class Agent(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val imageUrl: String,
    val jobTitle: String,
    val email: String,
    val phone: String,
    val university: String,
    val companyName: String,
    val department: String,
    val address: String,
    val bankIban: String,
    val cryptoWallet: String
)