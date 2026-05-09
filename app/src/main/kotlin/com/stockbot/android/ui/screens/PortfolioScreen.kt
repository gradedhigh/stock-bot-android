package com.stockbot.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.TrendingDown
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stockbot.android.api.ApiClient
import com.stockbot.android.api.PortfolioData
import com.stockbot.android.api.Position
import kotlinx.coroutines.launch

@Composable
fun PortfolioScreen() {
    var portfolio by remember { mutableStateOf<PortfolioData?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    val coroutineScope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            try {
                isLoading = true
                error = null
                portfolio = ApiClient.apiService.getPortfolio()
            } catch (e: Exception) {
                error = e.message ?: "Unknown error"
                portfolio = generateMockPortfolio()
            } finally {
                isLoading = false
            }
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1a1a1a))
    ) {
        if (isLoading && portfolio == null) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = Color(0xFF0099FF)
            )
        } else if (portfolio != null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    PortfolioHeader(portfolio!!)
                }
                
                item {
                    Text(
                        "Positions",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(8.dp)
                    )
                }
                
                items(portfolio!!.positions) { position ->
                    PositionCard(position)
                }
            }
        }
    }
}

@Composable
fun PortfolioHeader(portfolio: PortfolioData) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2a2a2a)
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                "Portfolio Value",
                color = Color(0xFF999999),
                fontSize = 14.sp
            )
            
            Text(
                "$${String.format("%.2f", portfolio.totalValue)}",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            
            Divider(
                color = Color(0xFF444444),
                modifier = Modifier.padding(vertical = 12.dp)
            )
            
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PnLCard(
                    label = "Day P&L",
                    value = "$${String.format("%.2f", portfolio.dayPnL)}",
                    percentage = "${String.format("%.2f", portfolio.dayReturn)}%",
                    isPositive = portfolio.dayPnL >= 0
                )
                
                PnLCard(
                    label = "Day Return",
                    value = "${String.format("%.2f", portfolio.dayReturn)}%",
                    percentage = "",
                    isPositive = portfolio.dayReturn >= 0
                )
            }
        }
    }
}

@Composable
fun PnLCard(label: String, value: String, percentage: String, isPositive: Boolean) {
    Column(
        modifier = Modifier
            .weight(1f)
            .background(
                color = if (isPositive) Color(0xFF1a3a1a) else Color(0xFF3a1a1a),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            label,
            color = Color(0xFF999999),
            fontSize = 12.sp
        )
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(top = 4.dp)
        ) {
            Icon(
                if (isPositive) Icons.Default.TrendingUp else Icons.Default.TrendingDown,
                contentDescription = label,
                tint = if (isPositive) Color(0xFF00FF00) else Color(0xFFFF0000),
                modifier = Modifier.size(16.dp)
            )
            
            Text(
                value,
                color = if (isPositive) Color(0xFF00FF00) else Color(0xFFFF0000),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
        
        if (percentage.isNotEmpty()) {
            Text(
                percentage,
                color = Color(0xFF999999),
                fontSize = 11.sp,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}

@Composable
fun PositionCard(position: Position) {
    val pnlColor = if (position.pnl >= 0) Color(0xFF00FF00) else Color(0xFFFF0000)
    val pnlIcon = if (position.pnl >= 0) Icons.Default.TrendingUp else Icons.Default.TrendingDown
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2a2a2a)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        position.symbol,
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "${position.quantity} shares",
                        color = Color(0xFF999999),
                        fontSize = 12.sp
                    )
                }
                
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            pnlIcon,
                            contentDescription = "P&L",
                            tint = pnlColor,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            "$${String.format("%.2f", position.pnl)}",
                            color = pnlColor,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        "${String.format("%.2f", position.pnlPercent)}%",
                        color = pnlColor,
                        fontSize = 12.sp
                    )
                }
            }
            
            Divider(
                color = Color(0xFF444444),
                modifier = Modifier.padding(vertical = 8.dp)
            )
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PositionInfo("Entry", "$${String.format("%.2f", position.entryPrice)}")
                PositionInfo("Current", "$${String.format("%.2f", position.currentPrice)}")
                PositionInfo("Value", "$${String.format("%.2f", position.value)}")
            }
        }
    }
}

@Composable
fun PositionInfo(label: String, value: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            label,
            color = Color(0xFF999999),
            fontSize = 11.sp
        )
        Text(
            value,
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

fun generateMockPortfolio(): PortfolioData {
    return PortfolioData(
        totalValue = 50000.00,
        dayPnL = 1250.50,
        dayReturn = 2.51,
        positions = listOf(
            Position(
                symbol = "AAPL",
                quantity = 50.0,
                entryPrice = 145.00,
                currentPrice = 150.25,
                pnl = 262.50,
                pnlPercent = 3.62,
                value = 7512.50
            ),
            Position(
                symbol = "MSFT",
                quantity = 30.0,
                entryPrice = 355.00,
                currentPrice = 362.01,
                pnl = 210.30,
                pnlPercent = 1.97,
                value = 10860.30
            ),
            Position(
                symbol = "GOOGL",
                quantity = 25.0,
                entryPrice = 150.00,
                currentPrice = 155.80,
                pnl = 145.00,
                pnlPercent = 3.87,
                value = 3895.00
            ),
            Position(
                symbol = "TSLA",
                quantity = 40.0,
                entryPrice = 250.00,
                currentPrice = 242.50,
                pnl = -300.00,
                pnlPercent = -2.80,
                value = 9700.00
            ),
        ),
        allocation = listOf()
    )
}
