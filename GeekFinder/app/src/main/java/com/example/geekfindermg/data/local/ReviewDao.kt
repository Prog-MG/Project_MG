package com.example.geekfindermg.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ReviewDao {

    @Query("SELECT * FROM reviews WHERE storeId = :storeId ORDER BY createdAt DESC")
    fun getByStore(storeId: Long): List<ReviewEntity>

    @Insert
    fun insert(review: ReviewEntity): Long

    @Query("DELETE FROM reviews WHERE storeId = :storeId")
    fun deleteByStore(storeId: Long)
}