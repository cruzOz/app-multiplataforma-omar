package edu.itvo.kmp1.shared.data.local.dao

import edu.itvo.kmp1.shared.data.local.entity.CustomerEntity
import kotlinx.coroutines.flow.Flow

interface CustomerDao {
    fun getCustomers(): Flow<List<CustomerEntity>>
    suspend fun findByCode(code: String): CustomerEntity?
    suspend fun insert(customer: CustomerEntity)
    suspend fun deleteByCode(code: String)
}
