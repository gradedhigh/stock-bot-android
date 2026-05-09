package com.stockbot.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.stockbot.android.ui.screens.*
import com.stockbot.android.ui.theme.StockBotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StockBotTheme {
                StockBotApp()
            }
        }
    }
}

@Composable
fun StockBotApp() {
    val navController = rememberNavController()
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1a1a1a)),
                containerColor = Color(0xFF1a1a1a),
                contentColor = Color(0xFF0099FF)
            ) {
                NavigationBarItem(
                    icon = { Icon(androidx.compose.material.icons.Icons.Default.Dashboard, contentDescription = "Signals") },
                    label = { Text("Signals") },
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                        navController.navigate("signals") {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF0099FF),
                        unselectedIconColor = Color(0xFF666666),
                        selectedTextColor = Color(0xFF0099FF),
                        unselectedTextColor = Color(0xFF666666),
                        indicatorColor = Color(0xFF2a2a2a)
                    )
                )
                NavigationBarItem(
                    icon = { Icon(androidx.compose.material.icons.Icons.Default.AccountBalance, contentDescription = "Portfolio") },
                    label = { Text("Portfolio") },
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        navController.navigate("portfolio") {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF0099FF),
                        unselectedIconColor = Color(0xFF666666),
                        selectedTextColor = Color(0xFF0099FF),
                        unselectedTextColor = Color(0xFF666666),
                        indicatorColor = Color(0xFF2a2a2a)
                    )
                )
                NavigationBarItem(
                    icon = { Icon(androidx.compose.material.icons.Icons.Default.Chat, contentDescription = "Chat") },
                    label = { Text("Chat") },
                    selected = selectedTab == 2,
                    onClick = {
                        selectedTab = 2
                        navController.navigate("chat") {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF0099FF),
                        unselectedIconColor = Color(0xFF666666),
                        selectedTextColor = Color(0xFF0099FF),
                        unselectedTextColor = Color(0xFF666666),
                        indicatorColor = Color(0xFF2a2a2a)
                    )
                )
                NavigationBarItem(
                    icon = { Icon(androidx.compose.material.icons.Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") },
                    selected = selectedTab == 3,
                    onClick = {
                        selectedTab = 3
                        navController.navigate("settings") {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF0099FF),
                        unselectedIconColor = Color(0xFF666666),
                        selectedTextColor = Color(0xFF0099FF),
                        unselectedTextColor = Color(0xFF666666),
                        indicatorColor = Color(0xFF2a2a2a)
                    )
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "signals",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("signals") { SignalsScreen() }
            composable("portfolio") { PortfolioScreen() }
            composable("chat") { ChatScreen() }
            composable("settings") { SettingsScreen() }
        }
    }
}
