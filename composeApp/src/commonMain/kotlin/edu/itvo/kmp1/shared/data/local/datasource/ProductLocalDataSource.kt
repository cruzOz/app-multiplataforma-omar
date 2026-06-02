package edu.itvo.kmp1.shared.data.local.datasource

import edu.itvo.kmp1.shared.data.local.dao.ProductDao
import edu.itvo.kmp1.shared.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

class ProductLocalDataSource(
    private val dao: ProductDao
) {
    fun getProducts(): Flow<List<ProductEntity>> {
        return dao.getProducts()
    }

    suspend fun findProductByCode(code: String): ProductEntity? {
        return dao.findByCode(code)
    }

    suspend fun saveProduct(product: ProductEntity) {
        dao.insert(product)
    }

    suspend fun deleteProduct(code: String) {
        dao.deleteByCode(code)
    }
}