package com.example.geekfindermg.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update


@Dao
interface StoreDao {

    @Query("SELECT * FROM stores")
    fun getAll(): List<StoreEntity>

    @Query("SELECT * FROM stores WHERE id = :id")
    fun getById(id: Long): StoreEntity?

    @Insert
    fun insert(store: StoreEntity): Long

    @Update
    fun update(store: StoreEntity)

    @Query("DELETE FROM stores WHERE id = :id")
    fun deleteById(id: Long)
}