package edu.itvo.kmp1.shared.data.local.dao

import edu.itvo.kmp1.shared.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

interface ProductDao {
    fun getProducts(): Flow<List<ProductEntity>>
    suspend fun findByCode(code: String): ProductEntity?
    suspend fun insert(product: ProductEntity)
    suspend fun deleteByCode(code: String)
}
