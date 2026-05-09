package com.stockbot.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stockbot.android.api.ApiClient
import com.stockbot.android.api.TradingSignal
import kotlinx.coroutines.launch

@Composable
fun SignalsScreen() {
    var signals by remember { mutableStateOf<List<TradingSignal>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var isRefreshing by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            loadSignals()
        }
    }
    
    suspend fun loadSignals() {
        try {
            isLoading = true
            error = null
            signals = ApiClient.apiService.getSignals()
        } catch (e: Exception) {
            error = e.message ?: "Unknown error"
            signals = generateMockSignals()
        } finally {
            isLoading = false
            isRefreshing = false
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1a1a1a))
    ) {
        if (isLoading && signals.isEmpty()) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = Color(0xFF0099FF)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Trading Signals",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        IconButton(
                            onClick = { 
                                coroutineScope.launch {
                                    isRefreshing = true
                                    loadSignals()
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Refresh,
                                contentDescription = "Refresh",
                                tint = Color(0xFF0099FF)
                            )
                        }
                    }
                }
                
                if (error != null) {
                    item {
                        Text(
                            "Error: $error",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            color = Color(0xFFFF0000),
                            fontSize = 12.sp
                        )
                    }
                }
                
                items(signals) { signal ->
                    SignalCard(signal = signal)
                }
            }
        }
    }
}

@Composable
fun SignalCard(signal: TradingSignal) {
    val actionColor = when (signal.action) {
        "BUY" -> Color(0xFF00FF00)
        "SELL" -> Color(0xFFFF0000)
        else -> Color(0xFF0099FF)
    }
    
    val actionIcon = when (signal.action) {
        "BUY" -> Icons.Default.ArrowUpward
        "SELL" -> Icons.Default.ArrowDownward
        else -> Icons.Default.ArrowUpward
    }
    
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
                        signal.symbol,
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "ID: ${signal.id.take(8)}",
                        color = Color(0xFF999999),
                        fontSize = 12.sp
                    )
                }
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(
                            color = actionColor.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(8.dp)
                ) {
                    Icon(
                        actionIcon,
                        contentDescription = signal.action,
                        tint = actionColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        signal.action,
                        color = actionColor,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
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
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PriceInfo("Current", signal.currentPrice)
                PriceInfo("Target", signal.targetPrice)
                PriceInfo("Stop Loss", signal.stopLoss)
            }
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "Confidence",
                        color = Color(0xFF999999),
                        fontSize = 12.sp
                    )
                    Text(
                        "${signal.confidence.toInt()}%",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                LinearProgressIndicator(
                    progress = (signal.confidence / 100f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    color = actionColor,
                    trackColor = Color(0xFF444444)
                )
            }
            
            Text(
                signal.reasoning,
                color = Color(0xFFCCCCCC),
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { },
                    modifier = Modifier
                        .weight(1f)
                        .height(36.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = actionColor
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Execute", fontSize = 12.sp)
                }
                OutlinedButton(
                    onClick = { },
                    modifier = Modifier
                        .weight(1f)
                        .height(36.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFF0099FF)
                    ),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color(0xFF0099FF))
                ) {
                    Text("Details", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun PriceInfo(label: String, price: Double) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            label,
            color = Color(0xFF999999),
            fontSize = 11.sp
        )
        Text(
            "$%.2f".format(price),
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

fun generateMockSignals(): List<TradingSignal> {
    return listOf(
        TradingSignal(
            id = "sig_001",
            symbol = "AAPL",
            action = "BUY",
            confidence = 85.0,
            currentPrice = 150.25,
            targetPrice = 165.00,
            stopLoss = 145.00,
            timestamp = System.currentTimeMillis(),
            reasoning = "Strong bullish momentum with breakout above 200-day MA"
        ),
        TradingSignal(
            id = "sig_002",
            symbol = "MSFT",
            action = "HOLD",
            confidence = 65.0,
            currentPrice = 362.01,
            targetPrice = 375.00,
            stopLoss = 355.00,
            timestamp = System.currentTimeMillis(),
            reasoning = "Consolidation phase, wait for confirmation"
        ),
        TradingSignal(
            id = "sig_003",
            symbol = "GOOGL",
            action = "BUY",
            confidence = 72.0,
            currentPrice = 155.80,
            targetPrice = 170.00,
            stopLoss = 150.00,
            timestamp = System.currentTimeMillis(),
            reasoning = "Positive earnings surprise, institutional buying"
        ),
    )
}
