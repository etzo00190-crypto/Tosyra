package com.tosyra.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF071525)
private val Panel = Color(0xFF10283D)
private val Ice = Color(0xFF8DE5F2)
private val Gold = Color(0xFFFFC857)
private val Muted = Color(0xFFB7C9D8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TosyraHome()
            }
        }
    }
}

@Composable
private fun TosyraHome() {
    var mining by remember { mutableStateOf(false) }
    var power by remember { mutableIntStateOf(125) }
    var level by remember { mutableIntStateOf(1) }
    var campCoins by remember { mutableIntStateOf(250) }
    var regularMiners by remember { mutableIntStateOf(1) }
    var superMiners by remember { mutableIntStateOf(0) }

    val minerCost = 100 + regularMiners * 75
    val superMinerCost = 500 + superMiners * 250
    val coinsPerMinute = regularMiners * 60 + superMiners * 360

    LaunchedEffect(mining) {
        while (mining) {
            delay(5000)
            campCoins += regularMiners * 5 + superMiners * 30
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Night) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(Brush.verticalGradient(listOf(Color(0xFF0D3048), Night, Color(0xFF06101C))))
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("TOSYRA", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
                    Text("ARCTIC MINING CAMP", color = Ice, fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Text("❄️", fontSize = 34.sp)
            }

            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("DEIN MINING-CAMP", color = Ice, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("🏔️  ❄️  🏭  ❄️  🏔️", fontSize = 30.sp, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(8.dp))
                    Text("Arktische Station · Stufe $level", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("Dein Abenteuer beginnt im ewigen Eis.", color = Muted, fontSize = 12.sp)
                    Spacer(Modifier.height(16.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        StatBlock("MINING-LEISTUNG", "$power GH/s")
                        StatBlock("CAMP-LEVEL", "$level")
                    }
                    Spacer(Modifier.height(16.dp))
                    Button(
                        onClick = { mining = !mining },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = if (mining) Color(0xFFB64B4B) else Color(0xFF1689A6)),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(if (mining) "MINING PAUSIEREN" else "MINING STARTEN", fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(if (mining) "Dein Demo-Miner ist eingeschaltet." else "Dein Demo-Miner wartet auf den Start.", color = Muted, fontSize = 11.sp)
                }
            }

            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("CAMP-MÜNZEN", color = Gold, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Text("$campCoins", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                        Text("Virtuelle Spielwährung · kein BTC", color = Muted, fontSize = 10.sp)
                        Text("Mining-Ertrag: $coinsPerMinute Münzen/Minute", color = Ice, fontSize = 10.sp)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("₿  SATOSHI-GUTHABEN", color = Ice, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        Text("0 sats", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Black)
                        Text("Noch keine Auszahlung", color = Color(0xFFFFD98A), fontSize = 10.sp)
                    }
                }
            }

            Text("DEINE MINER", color = Ice, fontWeight = FontWeight.Bold, fontSize = 14.sp, letterSpacing = 1.sp)
            MinerCard(
                title = "⛏️  Eis-Miner",
                subtitle = "Dein zuverlässiger Einsteiger-Miner",
                detail = "$regularMiners im Camp · +25 GH/s je Miner",
                cost = minerCost,
                canBuy = campCoins >= minerCost,
                onBuy = {
                    campCoins -= minerCost
                    regularMiners += 1
                    power += 25
                    level += 1
                }
            )
            MinerCard(
                title = "⚡  Super-Miner",
                subtitle = "Eine leistungsstarke Spezialanlage",
                detail = "$superMiners im Camp · +150 GH/s je Super-Miner",
                cost = superMinerCost,
                canBuy = campCoins >= superMinerCost,
                onBuy = {
                    campCoins -= superMinerCost
                    superMiners += 1
                    power += 150
                    level += 2
                },
                featured = true
            )

            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("CAMP VERBESSERN", color = Ice, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(Modifier.height(5.dp))
                    Text("Verbessere deine Station und erhöhe die Mining-Leistung.", color = Muted, fontSize = 11.sp)
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = { if (campCoins >= 200) { campCoins -= 200; power += 50; level += 1 } },
                        enabled = campCoins >= 200,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1689A6)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("UPGRADE · +50 GH/s · 200 Münzen")
                    }
                }
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MiniTile("🎯", "Missionen", "In Entwicklung", Modifier.weight(1f))
                MiniTile("🎁", "Tagesbonus", "In Entwicklung", Modifier.weight(1f))
                MiniTile("🏆", "Level", "Stufe $level", Modifier.weight(1f))
            }

            Text("TOSYRA · Frühe Testversion 0.2.0", color = Color(0xFF71889B), fontSize = 10.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun MinerCard(
    title: String,
    subtitle: String,
    detail: String,
    cost: Int,
    canBuy: Boolean,
    onBuy: () -> Unit,
    featured: Boolean = false
) {
    Card(colors = CardDefaults.cardColors(containerColor = if (featured) Color(0xFF17364B) else Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = if (featured) Gold else Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = Muted, fontSize = 11.sp)
            Text(detail, color = Ice, fontSize = 12.sp)
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = onBuy,
                enabled = canBuy,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1689A6)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("KAUFEN · $cost CAMP-MÜNZEN")
            }
        }
    }
}

@Composable
private fun StatBlock(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, color = Color(0xFF9FB5C7), fontSize = 9.sp, fontWeight = FontWeight.Bold)
        Text(value, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun MiniTile(icon: String, title: String, subtitle: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(15.dp)) {
        Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(icon, fontSize = 22.sp)
            Spacer(Modifier.height(5.dp))
            Text(title, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Color(0xFF9FB5C7), fontSize = 9.sp, textAlign = TextAlign.Center)
        }
    }
}
