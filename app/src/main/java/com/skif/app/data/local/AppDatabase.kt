package com.skif.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.skif.app.data.local.dao.UserDao
import com.skif.app.data.local.entity.UserEntity

@Database(entities = [UserEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
