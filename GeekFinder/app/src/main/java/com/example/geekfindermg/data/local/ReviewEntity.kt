package com.example.geekfindermg.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.geekfindermg.domain.model.Review

@Entity(tableName = "reviews")
data class ReviewEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val storeId: Long,
    val authorName: String,
    val rating: Int,
    val comment: String,
    val pricePaid: Double,
    val itemPhotoUri: String?,
    val createdAt: Long
)

fun ReviewEntity.toDomain(): Review {
    return Review(
        id = id,
        storeId = storeId,
        authorName = authorName,
        rating = rating,
        comment = comment,
        pricePaid = pricePaid,
        itemPhotoUri = itemPhotoUri,
        createdAt = createdAt
    )
}