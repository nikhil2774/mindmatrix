package com.hastakala.shop.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.hastakala.shop.data.local.ProductEntity
import com.hastakala.shop.data.local.SaleEntity
import com.hastakala.shop.repository.HastaKalaRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*

@OptIn(ExperimentalCoroutinesApi::class)
class HastaKalaViewModel(private val repository: HastaKalaRepository) : ViewModel() {

    val allProducts = repository.allProducts.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val lowStockProducts = repository.lowStockProducts.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val allSales = repository.allSales.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val totalRevenue = repository.totalRevenue.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    private val _searchQuery = MutableStateFlow("")
    val products = _searchQuery.flatMapLatest { query ->
        if (query.isEmpty()) repository.allProducts else repository.searchProducts(query)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun addProduct(name: String, color: String, stock: Int, price: Double) {
        viewModelScope.launch {
            repository.insertProduct(ProductEntity(name = name, color = color, stockQuantity = stock, price = price))
        }
    }

    fun updateProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.updateProduct(product)
        }
    }

    fun deleteProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.deleteProduct(product)
        }
    }

    fun makeSale(product: ProductEntity, quantity: Int) {
        viewModelScope.launch {
            val totalPrice = product.price * quantity
            repository.processSale(product, quantity, totalPrice)
        }
    }

    // Analytics
    val bestSellingProducts = allSales.map { sales ->
        sales.groupBy { it.productName }
            .mapValues { entry -> entry.value.sumOf { it.quantity } }
            .toList()
            .sortedByDescending { it.second }
            .take(5)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val salesByColor = allSales.map { sales ->
        sales.groupBy { it.color }
            .mapValues { entry -> entry.value.sumOf { it.quantity }.toFloat() }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())
}

class HastaKalaViewModelFactory(private val repository: HastaKalaRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HastaKalaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HastaKalaViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
