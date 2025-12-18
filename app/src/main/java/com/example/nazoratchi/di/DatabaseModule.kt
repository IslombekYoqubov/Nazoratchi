package com.example.nazoratchi.di

import android.content.Context
import androidx.room.Room
import com.example.nazoratchi.data.local.dao.UserDao
import com.example.nazoratchi.data.local.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {
    @Provides
    @Singleton
    fun getInstance(@ApplicationContext context: Context) : AppDatabase{
        return Room.databaseBuilder(
            context = context,
            name = "app_database",
            klass = AppDatabase::class.java
        ).build()
    }

    @Provides
    fun getDao(db : AppDatabase) : UserDao = db.userDao()
}