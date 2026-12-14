package com.example.geekfindermg.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.geekfindermg.domain.model.PriceLevel
import com.example.geekfindermg.domain.model.Store
import com.example.geekfindermg.domain.model.StoreCategory

@Entity(tableName = "stores")
data class StoreEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val category: String,
    val priceLevel: String,
    val openingHours: String,
    val phone: String,
    val latitude: Double,
    val longitude: Double,
    val photoUri: String?,
    val averageRating: Double
)

fun StoreEntity.toDomain(): Store {
    return Store(
        id = id,
        name = name,
        category = StoreCategory.valueOf(category),
        priceLevel = PriceLevel.valueOf(priceLevel),
        openingHours = openingHours,
        phone = phone,
        latitude = latitude,
        longitude = longitude,
        photoUri = photoUri,
        averageRating = averageRating
    )
}

fun Store.toEntity(id: Long, averageRating: Double): StoreEntity {
    return StoreEntity(
        id = id,
        name = name,
        category = category.name,
        priceLevel = priceLevel.name,
        openingHours = openingHours,
        phone = phone,
        latitude = latitude,
        longitude = longitude,
        photoUri = photoUri,
        averageRating = averageRating
    )
}