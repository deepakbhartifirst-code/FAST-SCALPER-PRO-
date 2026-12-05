package com.fastscalperpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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

private val Navy = Color(0xFF081321)
private val Panel = Color(0xFF122238)
private val Green = Color(0xFF22C58B)
private val Muted = Color(0xFF9FB0C5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FastScalperApp() }
    }
}

@Composable
fun FastScalperApp() {
    var selectedMarket by remember { mutableStateOf("BTCUSD") }
    var autoMode by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("Dashboard") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Navy, surface = Panel, primary = Green,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(containerColor = Navy, bottomBar = {
            NavigationBar(containerColor = Panel) {
                listOf("Dashboard", "Markets", "Signals", "Settings").forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = {
                            Icon(
                                imageVector = when (tab) {
                                    "Markets" -> Icons.Default.ShowChart
                                    "Signals" -> Icons.Default.Bolt
                                    "Settings" -> Icons.Default.Settings
                                    else -> Icons.Default.Dashboard
                                }, contentDescription = tab
                            )
                        },
                        label = { Text(tab) }
                    )
                }
            }
        }) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Column {
                        Text("FAST SCALPER PRO", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text("AI Trading Control Center", color = Muted, fontSize = 13.sp)
                    }
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        MetricCard("ACCOUNT", "DEMO", "Paper trading only", Modifier.weight(1f))
                        MetricCard("BOT STATUS", "OFFLINE", "EA/VPS not connected", Modifier.weight(1f))
                    }
                }
                item {
                    SectionTitle("Market Watch")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("BTCUSD", "XAUUSD", "XAGUSD", "EURUSD").forEach { symbol ->
                            FilterChip(
                                selected = selectedMarket == symbol,
                                onClick = { selectedMarket = symbol },
                                label = { Text(symbol) }
                            )
                        }
                    }
                    Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                        Column(Modifier.fillMaxWidth().padding(16.dp)) {
                            Text(selectedMarket, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text("Live price feed not connected", color = Muted)
                            Spacer(Modifier.height(12.dp))
                            Text("TREND: WAIT", color = Color(0xFFFFC857), fontWeight = FontWeight.Bold)
                            Text("Connect a verified broker/data feed to show real market analysis.",
                                color = Muted, fontSize = 12.sp)
                        }
                    }
                }
                item {
                    SectionTitle("Risk Controls")
                    Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            RiskRow("Risk per trade", "0.5% – 1.0%")
                            RiskRow("Daily loss limit", "2.0%")
                            RiskRow("Maximum open trades", "1")
                            RiskRow("Stop Loss", "Mandatory")
                            RiskRow("Martingale", "Disabled")
                        }
                    }
                }
                item {
                    SectionTitle("Bot Controls")
                    Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                        Column(Modifier.fillMaxWidth().padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text("Auto Trading", fontWeight = FontWeight.Bold)
                                    Text("Control is locked until EA + VPS + demo checks are connected.",
                                        color = Muted, fontSize = 12.sp)
                                }
                                Switch(checked = autoMode, onCheckedChange = { autoMode = false },
                                    enabled = false)
                            }
                            Spacer(Modifier.height(8.dp))
                            Button(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth()) {
                                Icon(Icons.Default.Stop, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Emergency Stop (not connected)")
                            }
                        }
                    }
                }
                item {
                    Text("Build 0.1.0 • Demo dashboard scaffold",
                        color = Muted, fontSize = 11.sp, modifier = Modifier.padding(vertical = 8.dp))
                }
            }
        }
    }
}

@Composable
fun MetricCard(title: String, value: String, detail: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(14.dp)) {
            Text(title, color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Text(value, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text(detail, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(title, fontSize = 17.sp, fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 8.dp))
}

@Composable
fun RiskRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted, fontSize = 13.sp)
        Text(value, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
    }
}
