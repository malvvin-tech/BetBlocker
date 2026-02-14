package com.betblocker.betblocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.betblocker.betblocker.R
import com.betblocker.betblocker.navigation.NavRoutes
import com.betblocker.betblocker.utils.UserSession

@Composable
fun HomeScreenWarrior(navController: NavController, drawerState: DrawerState, scope: kotlinx.coroutines.CoroutineScope) {
    var currentStreak by remember { mutableStateOf(UserSession.warriorStreak) }
    var showLevelUpDialog by remember { mutableStateOf(false) }
    var motivationText by remember { mutableStateOf("") }
    var newRankName by remember { mutableStateOf("") }
    val themeColor = Color(0xFFD32F2F) // Merah

    // Helper Rank Warrior
    fun getWarriorRank(value: Int): String {
        return when {
            value >= 150 -> "TRANSCENDENCE"
            value >= 120 -> "IMMORTAL"
            value >= 90  -> "TITAN"
            value >= 60  -> "HIGHLORD"
            value >= 30  -> "COMMANDER"
            value >= 21  -> "PALADIN"
            value >= 14  -> "KNIGHT"
            value >= 7   -> "VANGUARD"
            value >= 3   -> "SCOUT"
            else -> "NOVICE"
        }
    }
    val currentRank = getWarriorRank(currentStreak)

    // Panggil UI Base dari HomeScreen.kt
    BaseHomeUI(
        navController = navController,
        drawerState = drawerState,
        scope = scope,
        backgroundImage = R.drawable.bg_warrior,
        themeColor = themeColor,
        roleIcon = "⚔️",
        rankName = currentRank
    ) {
        // --- KONTEN KHUSUS WARRIOR ---

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            // PERBAIKAN: Pasang .weight(1f) di sini
            StatCard(
                label = "STREAK",
                value = "$currentStreak",
                subLabel = "HARI",
                themeColor = themeColor,
                modifier = Modifier.weight(1f)
            )

            // Kartu Kanan: Check In
            Card(
                modifier = Modifier.weight(1f).height(140.dp).clickable {
                    UserSession.addStreak()
                    currentStreak = UserSession.warriorStreak

                    val oldRank = getWarriorRank(UserSession.warriorStreak - 1)
                    val updatedRank = getWarriorRank(currentStreak)

                    if (updatedRank != oldRank) {
                        newRankName = updatedRank
                        motivationText = "Selamat! Perjuangan anda membuahkan hasil. Anda kini menyandang gelar $updatedRank."
                        showLevelUpDialog = true
                    }
                },
                colors = CardDefaults.cardColors(containerColor = themeColor.copy(alpha = 0.8f)),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
                    Icon(Icons.Default.CheckCircle, null, tint = Color.White, modifier = Modifier.size(32.dp))
                    Spacer(Modifier.height(8.dp))
                    Text("CHECK IN", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Panic Button
        ActionButton(
            title = "🚨 PANIC BUTTON",
            subtitle = "KETUK SAAT DARURAT",
            color = themeColor,
            onClick = { navController.navigate(NavRoutes.Panic.route) }
        )
    }

    if (showLevelUpDialog) {
        LevelUpDialog(newRankName, motivationText, themeColor) { showLevelUpDialog = false }
    }
}

@Composable
fun LevelUpDialog(rankName: String, motivation: String, color: Color, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(28.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF121212).copy(alpha = 0.95f)), border = BorderStroke(1.dp, color)) {
            Column(modifier = Modifier.padding(30.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🛡️", fontSize = 50.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Text("LEVEL UP!", color = color, fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(rankName, color = Color.White, fontSize = 32.sp, fontFamily = FontFamily.Serif, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(20.dp))
                Text(motivation, color = Color.White.copy(alpha = 0.8f), textAlign = TextAlign.Center, lineHeight = 22.sp, fontFamily = FontFamily.Serif)
                Spacer(modifier = Modifier.height(30.dp))
                Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = color), shape = RoundedCornerShape(50), modifier = Modifier.fillMaxWidth().height(52.dp)) {
                    Text("TERIMA KEKUATAN", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}