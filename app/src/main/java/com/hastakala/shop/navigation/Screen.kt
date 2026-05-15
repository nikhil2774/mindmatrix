package com.hastakala.shop.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object QuickBill : Screen("quick_bill", "Quick Bill", Icons.Default.Receipt)
    object Analytics : Screen("analytics", "Analytics", Icons.Default.BarChart)
    object Stock : Screen("stock", "Stock", Icons.Default.Inventory)
    object IncomeLog : Screen("income_log", "Income", Icons.Default.History)
}
