package com.hastakala.shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.LaunchedEffect
import com.hastakala.shop.data.local.HastaKalaDatabase
import com.hastakala.shop.repository.HastaKalaRepository
import com.hastakala.shop.ui.MainContent
import com.hastakala.shop.ui.theme.HastaKalaTheme
import com.hastakala.shop.viewmodel.HastaKalaViewModel
import com.hastakala.shop.viewmodel.HastaKalaViewModelFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = HastaKalaDatabase.getDatabase(applicationContext)
        val repository = HastaKalaRepository(database.dao())
        val factory = HastaKalaViewModelFactory(repository)

        enableEdgeToEdge()
        setContent {
            HastaKalaTheme {
                val viewModel: HastaKalaViewModel = viewModel(factory = factory)
                
                // Initialize sample data if empty
                LaunchedEffect(Unit) {
                    withContext(Dispatchers.IO) {
                        if (database.dao().getAllProductsSync().isEmpty()) {
                            populateSampleData(viewModel)
                        }
                    }
                }

                MainContent(viewModel)
            }
        }
    }

    private fun populateSampleData(viewModel: HastaKalaViewModel) {
        viewModel.addProduct("Banana Fiber Bag", "Red", 5, 450.0)
        viewModel.addProduct("Banana Fiber Bag", "Blue", 2, 450.0)
        viewModel.addProduct("Keychain", "Yellow", 10, 50.0)
        viewModel.addProduct("Handmade Basket", "Green", 3, 300.0)
        viewModel.addProduct("Jute Purse", "Black", 8, 200.0)
        viewModel.addProduct("Bamboo Lamp", "Natural", 1, 800.0)
    }
}
