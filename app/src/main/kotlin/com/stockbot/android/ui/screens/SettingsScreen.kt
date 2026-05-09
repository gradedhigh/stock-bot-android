package com.stockbot.android.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen() {
    var discordUrl by remember { mutableStateOf("") }
    var slackUrl by remember { mutableStateOf("") }
    var telegramToken by remember { mutableStateOf("") }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var darkModeEnabled by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1a1a1a))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "Settings",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        // Notifications Section
        item {
            SettingsSectionHeader("Notifications")
        }

        item {
            SettingsToggleItem(
                icon = Icons.Default.Notifications,
                title = "Enable Notifications",
                description = "Receive trading alerts",
                isChecked = notificationsEnabled,
                onCheckedChange = { notificationsEnabled = it }
            )
        }

        // Webhook Alerts Section
        item {
            SettingsSectionHeader("Webhook Alerts")
        }

        item {
            SettingsTextFieldItem(
                icon = Icons.Default.Link,
                title = "Discord Webhook",
                value = discordUrl,
                onValueChange = { discordUrl = it },
                placeholder = "Paste Discord webhook URL"
            )
        }

        item {
            SettingsTextFieldItem(
                icon = Icons.Default.Link,
                title = "Slack Webhook",
                value = slackUrl,
                onValueChange = { slackUrl = it },
                placeholder = "Paste Slack webhook URL"
            )
        }

        item {
            SettingsTextFieldItem(
                icon = Icons.Default.Link,
                title = "Telegram Bot Token",
                value = telegramToken,
                onValueChange = { telegramToken = it },
                placeholder = "Paste Telegram bot token"
            )
        }

        item {
            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0099FF)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Test Webhooks", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Display Section
        item {
            SettingsSectionHeader("Display")
        }

        item {
            SettingsToggleItem(
                icon = Icons.Default.DarkMode,
                title = "Dark Mode",
                description = "Use dark theme",
                isChecked = darkModeEnabled,
                onCheckedChange = { darkModeEnabled = it }
            )
        }

        // API Configuration
        item {
            SettingsSectionHeader("API Configuration")
        }

        item {
            SettingsClickableItem(
                icon = Icons.Default.Settings,
                title = "API Endpoint",
                description = "stockbot-vgvblvtj.manus.space"
            )
        }

        item {
            SettingsClickableItem(
                icon = Icons.Default.Settings,
                title = "Finnhub API",
                description = "Configure real-time data source"
            )
        }

        // About Section
        item {
            SettingsSectionHeader("About")
        }

        item {
            SettingsClickableItem(
                icon = Icons.Default.Info,
                title = "Version",
                description = "1.0.0"
            )
        }

        item {
            SettingsClickableItem(
                icon = Icons.Default.Info,
                title = "Documentation",
                description = "View user guide"
            )
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun SettingsSectionHeader(title: String) {
    Text(
        title,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF0099FF),
        modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
    )
}

@Composable
fun SettingsToggleItem(
    icon: androidx.compose.material.icons.Icons.Filled,
    title: String,
    description: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2a2a2a))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text(description, fontSize = 12.sp, color = Color(0xFF999999))
            }
            Switch(
                checked = isChecked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color(0xFF0099FF),
                    checkedTrackColor = Color(0xFF0099FF).copy(alpha = 0.3f)
                )
            )
        }
    }
}

@Composable
fun SettingsTextFieldItem(
    icon: androidx.compose.material.icons.Icons.Filled,
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2a2a2a))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1a1a1a), RoundedCornerShape(8.dp)),
                placeholder = { Text(placeholder, color = Color(0xFF666666), fontSize = 12.sp) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF1a1a1a),
                    unfocusedContainerColor = Color(0xFF1a1a1a),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedIndicatorColor = Color(0xFF0099FF),
                    unfocusedIndicatorColor = Color(0xFF3a3a3a)
                ),
                singleLine = true
            )
        }
    }
}

@Composable
fun SettingsClickableItem(
    icon: androidx.compose.material.icons.Icons.Filled,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2a2a2a))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text(description, fontSize = 12.sp, color = Color(0xFF999999))
            }
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = "Navigate",
                tint = Color(0xFF666666)
            )
        }
    }
}
