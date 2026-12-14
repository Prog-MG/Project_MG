package com.example.geekfindermg.data.local

import android.content.Context
import com.example.geekfindermg.Util.util
import com.example.geekfindermg.domain.model.Review
import com.example.geekfindermg.domain.model.Store
import com.example.geekfindermg.domain.model.StoreFilter
import com.example.geekfindermg.domain.repository.IGeekRepository


class GeekDbRepository(context: Context) : IGeekRepository {

    private val storeDao = GeekDatabase.getInstance(context).storeDao()
    private val reviewDao = GeekDatabase.getInstance(context).reviewDao()

    companion object {
        @Volatile
        private var instance: GeekDbRepository? = null

        fun getInstance(context: Context): GeekDbRepository {
            return instance ?: synchronized(this) {
                instance ?: GeekDbRepository(context.applicationContext).also { instance = it }
            }
        }
    }

    override fun getStores(): List<Store> {
        return storeDao.getAll().map { it.toDomain() }
    }

    override fun getStoreById(id: Long): Store? {
        return storeDao.getById(id)?.toDomain()
    }

    override fun searchStores(filter: StoreFilter): List<Store> {
        return getStores().filter { store ->
            val matchesQuery = filter.query.isBlank() ||
                    store.name.contains(filter.query.trim(), ignoreCase = true)
            val matchesCategory = filter.category == null || store.category == filter.category
            val matchesPrice = filter.priceLevel == null || store.priceLevel == filter.priceLevel
            val matchesRating = store.averageRating >= filter.minRating

            matchesQuery && matchesCategory && matchesPrice && matchesRating
        }
    }

    override fun addStore(store: Store): Store {
        val newId = storeDao.insert(store.toEntity(id = 0, averageRating = 0.0))
        return store.copy(id = newId, averageRating = 0.0)
    }

    override fun updateStore(store: Store): Boolean {
        val current = storeDao.getById(store.id) ?: return false
        storeDao.update(store.toEntity(id = current.id, averageRating = current.averageRating))
        return true
    }

    override fun deleteStore(id: Long): Boolean {
        storeDao.getById(id) ?: return false
        reviewDao.deleteByStore(id)
        storeDao.deleteById(id)
        return true
    }

    override fun getReviewsByStore(storeId: Long): List<Review> {
        return reviewDao.getByStore(storeId).map { it.toDomain() }
    }

    override fun addReview(review: Review): Review {
        val entity = ReviewEntity(
            storeId = review.storeId,
            authorName = review.authorName,
            rating = review.rating,
            comment = review.comment,
            pricePaid = review.pricePaid,
            itemPhotoUri = review.itemPhotoUri,
            createdAt = review.createdAt
        )
        val newId = reviewDao.insert(entity)
        refreshAverageRating(review.storeId)
        return review.copy(id = newId)
    }

    private fun refreshAverageRating(storeId: Long) {
        val ratings = reviewDao.getByStore(storeId).map { it.rating }
        val average = util.Rating.average(ratings)
        val store = storeDao.getById(storeId) ?: return
        storeDao.update(store.copy(averageRating = average))
    }
}
