package com.hastakala.shop.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.hastakala.shop.navigation.Screen
import com.hastakala.shop.ui.screens.*
import com.hastakala.shop.viewmodel.HastaKalaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContent(viewModel: HastaKalaViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                val items = listOf(
                    Screen.Home,
                    Screen.QuickBill,
                    Screen.Analytics,
                    Screen.Stock,
                    Screen.IncomeLog
                )
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentRoute == screen.route,
                        onClick = {
                            if (currentRoute != screen.route) {
                                navController.navigate(screen.route) {
                                    popUpTo(Screen.Home.route) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) { HomeScreen(viewModel, navController) }
            composable(Screen.QuickBill.route) { QuickBillScreen(viewModel) }
            composable(Screen.Analytics.route) { AnalyticsScreen(viewModel) }
            composable(Screen.Stock.route) { StockScreen(viewModel) }
            composable(Screen.IncomeLog.route) { IncomeLogScreen(viewModel) }
        }
    }
}
