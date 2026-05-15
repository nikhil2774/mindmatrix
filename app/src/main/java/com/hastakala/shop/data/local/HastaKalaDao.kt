package com.hastakala.shop.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface HastaKalaDao {
    // Products
    @Query("SELECT * FROM products")
    fun getAllProducts(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products")
    suspend fun getAllProductsSync(): List<ProductEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductEntity)

    @Update
    suspend fun updateProduct(product: ProductEntity)

    @Delete
    suspend fun deleteProduct(product: ProductEntity)

    @Query("SELECT * FROM products WHERE stockQuantity <= 2")
    fun getLowStockProducts(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE name LIKE '%' || :searchQuery || '%'")
    fun searchProducts(searchQuery: String): Flow<List<ProductEntity>>

    // Sales
    @Insert
    suspend fun insertSale(sale: SaleEntity)

    @Query("SELECT * FROM sales ORDER BY timestamp DESC")
    fun getAllSales(): Flow<List<SaleEntity>>

    @Query("SELECT * FROM sales WHERE timestamp >= :startTime ORDER BY timestamp DESC")
    fun getSalesFrom(startTime: Long): Flow<List<SaleEntity>>

    @Query("SELECT SUM(totalPrice) FROM sales")
    fun getTotalRevenue(): Flow<Double?>

    @Query("SELECT SUM(totalPrice) FROM sales WHERE timestamp >= :startTime")
    fun getRevenueFrom(startTime: Long): Flow<Double?>
}
