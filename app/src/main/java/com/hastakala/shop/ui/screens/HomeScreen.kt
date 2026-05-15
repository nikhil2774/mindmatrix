package com.hastakala.shop.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.hastakala.shop.navigation.Screen
import com.hastakala.shop.viewmodel.HastaKalaViewModel
import java.text.NumberFormat
import java.util.*

@Composable
fun HomeScreen(viewModel: HastaKalaViewModel, navController: NavController) {
    val totalRevenue by viewModel.totalRevenue.collectAsState()
    val lowStockItems by viewModel.lowStockProducts.collectAsState()
    val bestSellers by viewModel.bestSellingProducts.collectAsState()

    val currencyFormatter = NumberFormat.getCurrencyInstance(Locale("en", "IN"))

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Namaste Artisan!",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Here's how your shop is doing today.",
                style = MaterialTheme.typography.bodyLarge
            )
        }

        item {
            SummaryCard(
                title = "Total Income",
                value = currencyFormatter.format(totalRevenue ?: 0.0),
                icon = Icons.Default.Payments,
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                SummaryCard(
                    title = "Low Stock",
                    value = "${lowStockItems.size} Items",
                    icon = Icons.Default.Warning,
                    containerColor = if (lowStockItems.isNotEmpty()) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(Screen.Stock.route) }
                )
                SummaryCard(
                    title = "Best Seller",
                    value = bestSellers.firstOrNull()?.first ?: "None",
                    icon = Icons.Default.Star,
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Text(text = "Quick Actions", style = MaterialTheme.typography.titleLarge)
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                ActionCard("Quick Bill", Icons.Default.Receipt, Modifier.weight(1f)) {
                    navController.navigate(Screen.QuickBill.route)
                }
                ActionCard("View Analytics", Icons.Default.PieChart, Modifier.weight(1f)) {
                    navController.navigate(Screen.Analytics.route)
                }
            }
        }
    }
}

@Composable
fun SummaryCard(
    title: String,
    value: String,
    icon: ImageVector,
    containerColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = modifier.then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, style = MaterialTheme.typography.labelLarge)
            Text(text = value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ActionCard(title: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, style = MaterialTheme.typography.labelLarge)
        }
    }
}
