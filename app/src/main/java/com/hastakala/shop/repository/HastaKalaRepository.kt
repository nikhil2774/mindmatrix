package com.hastakala.shop.repository

import com.hastakala.shop.data.local.HastaKalaDao
import com.hastakala.shop.data.local.ProductEntity
import com.hastakala.shop.data.local.SaleEntity
import kotlinx.coroutines.flow.Flow

class HastaKalaRepository(private val dao: HastaKalaDao) {
    val allProducts: Flow<List<ProductEntity>> = dao.getAllProducts()
    val lowStockProducts: Flow<List<ProductEntity>> = dao.getLowStockProducts()
    val allSales: Flow<List<SaleEntity>> = dao.getAllSales()
    val totalRevenue: Flow<Double?> = dao.getTotalRevenue()

    suspend fun insertProduct(product: ProductEntity) = dao.insertProduct(product)
    suspend fun updateProduct(product: ProductEntity) = dao.updateProduct(product)
    suspend fun deleteProduct(product: ProductEntity) = dao.deleteProduct(product)
    fun searchProducts(query: String) = dao.searchProducts(query)

    suspend fun insertSale(sale: SaleEntity) = dao.insertSale(sale)
    fun getSalesFrom(startTime: Long) = dao.getSalesFrom(startTime)
    fun getRevenueFrom(startTime: Long) = dao.getRevenueFrom(startTime)

    suspend fun processSale(product: ProductEntity, quantity: Int, totalPrice: Double) {
        val updatedProduct = product.copy(stockQuantity = product.stockQuantity - quantity)
        dao.updateProduct(updatedProduct)
        val sale = SaleEntity(
            productName = product.name,
            color = product.color,
            quantity = quantity,
            totalPrice = totalPrice
        )
        dao.insertSale(sale)
    }
}
