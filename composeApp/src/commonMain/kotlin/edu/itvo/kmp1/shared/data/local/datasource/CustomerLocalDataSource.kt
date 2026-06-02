package edu.itvo.kmp1.shared.data.local.datasource

import edu.itvo.kmp1.shared.data.local.dao.CustomerDao
import edu.itvo.kmp1.shared.data.local.entity.CustomerEntity
import kotlinx.coroutines.flow.Flow

class CustomerLocalDataSource(
    private val dao: CustomerDao
) {
    fun getCustomers(): Flow<List<CustomerEntity>> {
        return dao.getCustomers()
    }

    suspend fun findCustomerByCode(code: String): CustomerEntity? {
        return dao.findByCode(code)
    }

    suspend fun saveCustomer(customer: CustomerEntity) {
        dao.insert(customer)
    }

    suspend fun deleteCustomer(code: String) {
        dao.deleteByCode(code)
    }
}