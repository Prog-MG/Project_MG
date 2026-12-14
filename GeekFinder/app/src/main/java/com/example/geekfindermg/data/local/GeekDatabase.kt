package com.example.geekfindermg.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [StoreEntity::class, ReviewEntity::class], version = 1)
abstract class GeekDatabase : RoomDatabase() {

    abstract fun storeDao(): StoreDao
    abstract fun reviewDao(): ReviewDao

    companion object {
        @Volatile
        private var instance: GeekDatabase? = null

        fun getInstance(context: Context): GeekDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    GeekDatabase::class.java,
                    "geek_finder.db"
                )
                    .allowMainThreadQueries()
                    .build()
                    .also { instance = it }
            }
        }
    }
}