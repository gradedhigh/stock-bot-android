package com.stockbot.android.api

import retrofit2.http.*
import kotlinx.serialization.Serializable

// ============ Data Models ============

@Serializable
data class TradingSignal(
    val id: String,
    val symbol: String,
    val action: String, // BUY, SELL, HOLD
    val confidence: Double, // 0-100
    val currentPrice: Double,
    val targetPrice: Double,
    val stopLoss: Double,
    val timestamp: Long,
    val reasoning: String
)

@Serializable
data class PortfolioData(
    val totalValue: Double,
    val dayPnL: Double,
    val dayReturn: Double,
    val positions: List<Position>,
    val allocation: List<Allocation>
)

@Serializable
data class Position(
    val symbol: String,
    val quantity: Double,
    val entryPrice: Double,
    val currentPrice: Double,
    val pnl: Double,
    val pnlPercent: Double,
    val value: Double
)

@Serializable
data class Allocation(
    val symbol: String,
    val percentage: Double,
    val value: Double
)

@Serializable
data class ChatMessage(
    val id: String,
    val role: String, // user, assistant
    val content: String,
    val timestamp: Long
)

@Serializable
data class ChatRequest(
    val message: String,
    val conversationId: String? = null
)

@Serializable
data class ChatResponse(
    val conversationId: String,
    val message: ChatMessage,
    val suggestions: List<String>? = null
)

@Serializable
data class WebhookConfig(
    val id: String,
    val type: String, // DISCORD, SLACK, TELEGRAM
    val url: String,
    val enabled: Boolean,
    val testable: Boolean
)

@Serializable
data class WebhookTestRequest(
    val type: String,
    val url: String,
    val message: String
)

@Serializable
data class WebhookTestResponse(
    val success: Boolean,
    val message: String
)

@Serializable
data class BacktestResult(
    val id: String,
    val strategy: String,
    val startDate: String,
    val endDate: String,
    val totalReturn: Double,
    val sharpeRatio: Double,
    val maxDrawdown: Double,
    val winRate: Double,
    val trades: Int
)

@Serializable
data class CompanyProfile(
    val symbol: String,
    val name: String,
    val description: String,
    val sector: String,
    val industry: String,
    val website: String,
    val logo: String,
    val marketCap: Long,
    val pe: Double,
    val eps: Double
)

@Serializable
data class MarketData(
    val symbol: String,
    val price: Double,
    val bid: Double,
    val ask: Double,
    val volume: Long,
    val timestamp: Long,
    val change: Double,
    val changePercent: Double
)

@Serializable
data class HistoricalData(
    val symbol: String,
    val data: List<CandleData>
)

@Serializable
data class CandleData(
    val timestamp: Long,
    val open: Double,
    val high: Double,
    val low: Double,
    val close: Double,
    val volume: Long
)

// ============ API Service Interface ============

interface ApiService {
    
    // Trading Signals
    @GET("api/trpc/realtime.getSignals")
    suspend fun getSignals(): List<TradingSignal>
    
    @GET("api/trpc/realtime.getSignal")
    suspend fun getSignal(@Query("symbol") symbol: String): TradingSignal
    
    // Portfolio
    @GET("api/trpc/portfolio.getPortfolio")
    suspend fun getPortfolio(): PortfolioData
    
    @GET("api/trpc/portfolio.getPositions")
    suspend fun getPositions(): List<Position>
    
    @GET("api/trpc/portfolio.getPosition")
    suspend fun getPosition(@Query("symbol") symbol: String): Position
    
    // Chat
    @POST("api/trpc/chat.sendMessage")
    suspend fun sendChatMessage(@Body request: ChatRequest): ChatResponse
    
    @GET("api/trpc/chat.getHistory")
    suspend fun getChatHistory(@Query("conversationId") conversationId: String): List<ChatMessage>
    
    @GET("api/trpc/chat.getConversations")
    suspend fun getConversations(): List<String>
    
    // Webhooks
    @GET("api/trpc/webhooks.getConfigs")
    suspend fun getWebhookConfigs(): List<WebhookConfig>
    
    @POST("api/trpc/webhooks.updateConfig")
    suspend fun updateWebhookConfig(@Body config: WebhookConfig): WebhookConfig
    
    @POST("api/trpc/webhooks.testWebhook")
    suspend fun testWebhook(@Body request: WebhookTestRequest): WebhookTestResponse
    
    // Backtesting
    @GET("api/trpc/backtest.getResults")
    suspend fun getBacktestResults(): List<BacktestResult>
    
    @GET("api/trpc/backtest.getResult")
    suspend fun getBacktestResult(@Query("id") id: String): BacktestResult
    
    // Market Data
    @GET("api/trpc/market.getCompanyProfile")
    suspend fun getCompanyProfile(@Query("symbol") symbol: String): CompanyProfile
    
    @GET("api/trpc/market.getMarketData")
    suspend fun getMarketData(@Query("symbol") symbol: String): MarketData
    
    @GET("api/trpc/market.getHistoricalData")
    suspend fun getHistoricalData(
        @Query("symbol") symbol: String,
        @Query("from") from: Long,
        @Query("to") to: Long
    ): HistoricalData
    
    // Real-time WebSocket
    @GET("api/trpc/realtime.subscribe")
    suspend fun subscribeToRealtime(@Query("symbols") symbols: String): String
}
