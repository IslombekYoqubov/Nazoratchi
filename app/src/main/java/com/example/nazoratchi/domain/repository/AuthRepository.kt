package com.example.nazoratchi.domain.repository

interface AuthRepository {
    suspend fun isLogin() : Boolean
    suspend fun loginUser()
}