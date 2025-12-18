package com.example.nazoratchi.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.nazoratchi.data.local.entity.User

@Dao
interface UserDao {
    @Query("SELECT * from user")
    fun getUsers() : List<User>

    @Insert
    fun addUser(user: User)

    @Delete
    fun deleteUser(user: User)
}