package com.betblocker.betblocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.betblocker.betblocker.R

// Data class
data class RankDetail(
    val level: Int,
    val name: String,
    val desc: String,
    val requirement: String
)

@Composable
fun AboutRoleScreen(navController: NavController) {
    var activeTab by remember { mutableStateOf("WARRIOR") }
    var selectedRank by remember { mutableStateOf<RankDetail?>(null) }
    var selectedHiddenJob by remember { mutableStateOf<Pair<String, String>?>(null) }

    val serifFont = FontFamily.Serif

    // Data Rank Warrior
    val warriorRanks = listOf(
        RankDetail(1, "NOVICE", "Langkah awal pejuang.", "1 Hari Streak"),
        RankDetail(2, "SCOUT", "Mulai mengintai musuh.", "3 Hari Streak"),
        RankDetail(3, "VANGUARD", "Garda depan pertahanan.", "7 Hari Streak"),
        RankDetail(4, "KNIGHT", "Ksatria yang teguh.", "14 Hari Streak"),
        RankDetail(5, "PALADIN", "Ksatria suci pelindung.", "21 Hari Streak"),
        RankDetail(6, "COMMANDER", "Pemimpin kendali diri.", "30 Hari Streak"),
        RankDetail(7, "HIGHLORD", "Penguasa tinggi mental.", "60 Hari Streak"),
        RankDetail(8, "TITAN", "Kekuatan raksasa tak tergoyahkan.", "90 Hari Streak"),
        RankDetail(9, "IMMORTAL", "Tekad yang abadi.", "120 Hari Streak"),
        RankDetail(10, "TRANSCENDENCE", "Melampaui batas manusia.", "150 Hari Streak")
    )

    // Data Rank Guardian
    val guardianRanks = listOf(
        RankDetail(1, "WATCHER", "Mulai mengamati.", "1 Laporan"),
        RankDetail(2, "DEFENDER", "Pelindung komunitas.", "5 Laporan"),
        RankDetail(3, "SENTINEL", "Penjaga perbatasan.", "10 Laporan"),
        RankDetail(4, "WARDEN", "Sipir penjara digital.", "25 Laporan"),
        RankDetail(5, "KEEPER", "Pemegang kunci keamanan.", "50 Laporan"),
        RankDetail(6, "JUSTICAR", "Penegak keadilan.", "100 Laporan"),
        RankDetail(7, "INQUISITOR", "Pemburu situs judi.", "250 Laporan"),
        RankDetail(8, "VINDICATOR", "Pembalas kejahatan.", "500 Laporan"),
        RankDetail(9, "SERAPHIM", "Malaikat pelindung.", "1000 Laporan"),
        RankDetail(10, "DEITY", "Dewa pelindung internet.", "2500 Laporan")
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.leaves_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.85f)))

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            // HEADER
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, "Back", tint = Color.White)
                }
                Text("ROLE ARCHIVE", color = Color.White, fontWeight = FontWeight.Bold, fontFamily = serifFont, fontSize = 20.sp, modifier = Modifier.padding(start = 8.dp), letterSpacing = 2.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // TAB SELECTOR
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = { activeTab = "WARRIOR" },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = if(activeTab == "WARRIOR") Color(0xFFD32F2F) else Color.DarkGray),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("WARRIOR", fontFamily = serifFont, fontWeight = FontWeight.Bold) }

                Button(
                    onClick = { activeTab = "GUARDIAN" },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = if(activeTab == "GUARDIAN") Color(0xFF1976D2) else Color.DarkGray),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("GUARDIAN", fontFamily = serifFont, fontWeight = FontWeight.Bold) }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // GRID LEVEL 1-10 (PERBAIKAN: Alignment.Start untuk Rata Kiri)
            Text("LEVEL PROGRESSION", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = serifFont)
            Spacer(modifier = Modifier.height(10.dp))

            val currentRanks = if(activeTab == "WARRIOR") warriorRanks else guardianRanks

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.height(350.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(currentRanks) { rank ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { selectedRank = rank },
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        // FIX: Menggunakan Alignment.Start agar tulisan rata kiri, sama seperti Hidden Jobs
                        Column(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalAlignment = Alignment.Start) {
                            Text("LVL ${rank.level}", color = Color.Gray, fontSize = 10.sp, fontFamily = serifFont)
                            Spacer(Modifier.height(4.dp))
                            Text(rank.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp, fontFamily = serifFont)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // HIDDEN JOBS SECTION
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text("HIDDEN JOBS (SPECIAL PRIVILEGE)", color = Color(0xFFFFD700), fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = serifFont)
                Spacer(modifier = Modifier.height(12.dp))

                HiddenJobCard(title = "THE SAINT", color = Color(0xFFE91E63), icon = Icons.Default.Favorite, privilege = "Glow Pink Chat") {
                    selectedHiddenJob = "THE SAINT" to "Penyembuh jiwa. Privilege: Bubble Chat dengan efek cahaya Merah Muda."
                }
                Spacer(modifier = Modifier.height(10.dp))

                HiddenJobCard(title = "THE STRATEGIST", color = Color(0xFFD4AF37), icon = Icons.Default.Star, privilege = "Golden Chat Bubble") {
                    selectedHiddenJob = "THE STRATEGIST" to "Ahli keuangan. Privilege: Bubble Chat Emas Eksklusif."
                }
                Spacer(modifier = Modifier.height(10.dp))

                HiddenJobCard(title = "THE SCHOLAR", color = Color(0xFF9C27B0), icon = Icons.Default.Info, privilege = "Deep Purple Chat") {
                    selectedHiddenJob = "THE SCHOLAR" to "Cendekiawan. Privilege: Bubble Chat Ungu Eksklusif."
                }
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }

    // --- POP-UP DIALOGS ---

    // 1. Dialog Detail Rank
    if (selectedRank != null) {
        val themeColor = if(activeTab == "WARRIOR") Color(0xFFD32F2F) else Color(0xFF1976D2)
        Dialog(onDismissRequest = { selectedRank = null }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A).copy(alpha = 0.95f)),
                border = BorderStroke(1.dp, themeColor.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("LEVEL ${selectedRank!!.level}", color = Color.Gray, fontSize = 12.sp, fontFamily = serifFont)
                    Text(selectedRank!!.name, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, fontFamily = serifFont, letterSpacing = 1.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(selectedRank!!.desc, color = Color.White.copy(alpha = 0.8f), textAlign = TextAlign.Center, fontFamily = serifFont)
                    Spacer(modifier = Modifier.height(24.dp))
                    Card(
                        colors = CardDefaults.cardColors(containerColor = themeColor.copy(alpha = 0.1f)),
                        border = BorderStroke(1.dp, themeColor.copy(alpha = 0.3f)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("SYARAT", fontSize = 10.sp, color = themeColor, fontWeight = FontWeight.Bold)
                            Text(selectedRank!!.requirement, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { selectedRank = null },
                        colors = ButtonDefaults.buttonColors(containerColor = themeColor),
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("TUTUP", color = Color.White, fontWeight = FontWeight.Bold) }
                }
            }
        }
    }

    // 2. Dialog Hidden Job
    if (selectedHiddenJob != null) {
        val jobTitle = selectedHiddenJob!!.first
        val jobColor = when(jobTitle) {
            "THE SAINT" -> Color(0xFFE91E63)
            "THE STRATEGIST" -> Color(0xFFD4AF37)
            else -> Color(0xFF9C27B0)
        }
        Dialog(onDismissRequest = { selectedHiddenJob = null }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A).copy(alpha = 0.95f)),
                border = BorderStroke(1.dp, jobColor.copy(alpha = 0.8f))
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Star, null, tint = jobColor, modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(jobTitle, color = jobColor, fontSize = 22.sp, fontWeight = FontWeight.Bold, fontFamily = serifFont, letterSpacing = 2.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(selectedHiddenJob!!.second, color = Color.White.copy(alpha = 0.9f), textAlign = TextAlign.Center, lineHeight = 22.sp, fontFamily = serifFont)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { selectedHiddenJob = null },
                        colors = ButtonDefaults.buttonColors(containerColor = jobColor),
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("MENGERTI", color = Color.White, fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}

@Composable
fun HiddenJobCard(title: String, color: Color, icon: androidx.compose.ui.graphics.vector.ImageVector, privilege: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
        border = BorderStroke(1.dp, color.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            // FIX: Column di sini sudah otomatis rata kiri (Start), jadi sekarang Grid di atas juga mengikuti.
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = color, fontWeight = FontWeight.Bold, fontSize = 16.sp, fontFamily = FontFamily.Serif)
                Text(privilege, color = Color.Gray, fontSize = 11.sp, fontFamily = FontFamily.Serif)
            }
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
        }
    }
}