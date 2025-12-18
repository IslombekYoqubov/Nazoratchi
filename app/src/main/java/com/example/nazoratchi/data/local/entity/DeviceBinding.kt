package com.example.nazoratchi.data.local.entity

import androidx.room.Entity
import com.example.nazoratchi.data.enums.DeviceStatus

@Entity
data class DeviceBinding (
    val deviceId : String,
    val userLogin : String,
    val status : DeviceStatus
)