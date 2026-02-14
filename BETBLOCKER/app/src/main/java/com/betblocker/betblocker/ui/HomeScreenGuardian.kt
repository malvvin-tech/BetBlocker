package com.betblocker.betblocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.betblocker.betblocker.R
import com.betblocker.betblocker.navigation.NavRoutes
import com.betblocker.betblocker.utils.UserSession

@Composable
fun HomeScreenGuardian(navController: NavController, drawerState: DrawerState, scope: kotlinx.coroutines.CoroutineScope, role: String) {
    val currentReports = UserSession.guardianExp
    val themeColor = Color(0xFF1976D2) // Biru

    // Helper Rank Guardian
    fun getGuardianRank(value: Int): String {
        return when {
            value >= 2500 -> "DEITY"
            value >= 1000 -> "SERAPHIM"
            value >= 500  -> "VINDICATOR"
            value >= 250  -> "INQUISITOR"
            value >= 100  -> "JUSTICAR"
            value >= 50   -> "KEEPER"
            value >= 25   -> "WARDEN"
            value >= 10   -> "SENTINEL"
            value >= 5    -> "DEFENDER"
            else -> "WATCHER"
        }
    }
    fun getNextTarget(current: Int): Int {
        val targets = listOf(5, 10, 25, 50, 100, 250, 500, 1000, 2500)
        return targets.firstOrNull { it > current } ?: 2500
    }

    val currentRank = getGuardianRank(currentReports)
    val nextTarget = getNextTarget(currentReports)
    val progress = (currentReports.toFloat() / nextTarget.toFloat()).coerceIn(0f, 1f)
    val percentage = (progress * 100).toInt()

    // Panggil UI Base dari HomeScreen.kt
    BaseHomeUI(
        navController = navController,
        drawerState = drawerState,
        scope = scope,
        backgroundImage = R.drawable.bg_guardian,
        themeColor = themeColor,
        roleIcon = "🛡️",
        rankName = currentRank
    ) {
        // --- KONTEN KHUSUS GUARDIAN (DEFENDER) ---

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            // PERBAIKAN: Pasang .weight(1f) di sini
            StatCard(
                label = "LAPORAN",
                value = "$currentReports",
                subLabel = "LINK",
                themeColor = themeColor,
                modifier = Modifier.weight(1f)
            )

            // Kartu Kanan: EXP Progress
            Card(
                modifier = Modifier.weight(1f).height(140.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.6f)),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, themeColor.copy(alpha = 0.5f))
            ) {
                Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
                    Text("NEXT RANK", fontSize = 10.sp, color = Color.White.copy(alpha = 0.7f), fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("$percentage%", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = themeColor)
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = progress,
                        modifier = Modifier.width(80.dp).height(6.dp).clip(RoundedCornerShape(50)),
                        color = themeColor,
                        trackColor = Color.White.copy(alpha = 0.2f)
                    )
                    Spacer(Modifier.height(6.dp))
                    Text("$currentReports / $nextTarget EXP", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Tombol Lapor Link
        ActionButton(
            title = "📝 LAPOR LINK",
            subtitle = "KETUK UNTUK MEMBASMI",
            color = themeColor,
            onClick = { navController.navigate(NavRoutes.Report.route) }
        )
    }
}