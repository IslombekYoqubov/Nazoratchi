package com.example.nazoratchi.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.nazoratchi.domain.enums.UserRole

@Entity
data class User (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name : String,
    val login : String,
    val password : String,
    val activeDeviceId : String,
    val isBlocked : Boolean,
    val userRole : UserRole = UserRole.USER
)