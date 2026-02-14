package com.betblocker.betblocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.betblocker.betblocker.R

// Data model
data class InfoCardData(
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

@Composable
fun AboutAppScreen(navController: NavController) {
    var activeTab by remember { mutableStateOf("APP") }
    var showDeveloperDialog by remember { mutableStateOf(false) }
    val serifFont = FontFamily.Serif

    val appFeatures = listOf(
        InfoCardData("Panic Button", "Tombol darurat anti-relapse.", Icons.Default.Warning),
        InfoCardData("Global Chat", "Komunitas pejuang solid.", Icons.Default.Email),
        InfoCardData("Rank System", "Gamifikasi progres pemulihan.", Icons.Default.Star),
        InfoCardData("Safe Browser", "Jelajah internet tanpa judi.", Icons.Default.Search),
        InfoCardData("Journaling", "Catat emosi dan pemicu.", Icons.Default.Edit),
        InfoCardData("Blocker", "Blokir akses situs berbahaya.", Icons.Default.Lock)
    )

    val teamMembers = listOf(
        InfoCardData("Developer", "Klik untuk lihat anggota.", Icons.Default.Person),
        InfoCardData("Designer", "UI/UX & Visual Artist.", Icons.Default.Face),
        InfoCardData("Community", "Para Pejuang Tangguh.", Icons.Default.Favorite),
        InfoCardData("Vision", "Indonesia Bebas Judi Online.", Icons.Default.Info)
    )

    val currentData = if (activeTab == "APP") appFeatures else teamMembers
    val themeColor = if (activeTab == "APP") Color(0xFF009688) else Color(0xFFFF9800)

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
                Text(
                    text = "TENTANG",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontFamily = serifFont,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(start = 8.dp),
                    letterSpacing = 2.sp
                )
            }
            Spacer(modifier = Modifier.height(20.dp))

            // TAB SELECTOR
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = { activeTab = "APP" },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = if(activeTab == "APP") Color(0xFF009688) else Color.DarkGray),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("ABOUT APP", fontFamily = serifFont, fontWeight = FontWeight.Bold) }
                Button(
                    onClick = { activeTab = "US" },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = if(activeTab == "US") Color(0xFFFF9800) else Color.DarkGray),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("ABOUT US", fontFamily = serifFont, fontWeight = FontWeight.Bold) }
            }
            Spacer(modifier = Modifier.height(24.dp))

            // CONTENT
            if (activeTab == "APP") {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                ) {
                    Text(
                        text = "\"Kadang malam terasa panjang, godaan terasa dekat.\n" +
                                "Bet Blocker hadir bukan untuk menghakimi, tapi untuk mengingatkan:\n" +
                                "Kamu layak dapat kesempatan kedua.\n\n" +
                                "Kami di sini, menemanimu langkah demi langkah.\"",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 12.sp,
                        fontFamily = serifFont,
                        fontStyle = FontStyle.Italic,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Divider(color = Color.White.copy(alpha = 0.2f))
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text(
                text = if (activeTab == "APP") "FITUR UNGGULAN" else "TIM & VISI KAMI",
                color = Color.Gray,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = serifFont
            )
            Spacer(modifier = Modifier.height(10.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(currentData) { item ->
                    val isDeveloperCard = activeTab == "US" && item.title == "Developer"
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
                        border = BorderStroke(1.dp, if(isDeveloperCard) themeColor else Color.White.copy(alpha = 0.2f)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth().clickable(enabled = isDeveloperCard) {
                            if (isDeveloperCard) showDeveloperDialog = true
                        }
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp).fillMaxWidth(),
                            horizontalAlignment = Alignment.Start
                        ) {
                            Icon(item.icon, null, tint = themeColor, modifier = Modifier.size(28.dp))
                            Spacer(Modifier.height(8.dp))
                            Text(item.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp, fontFamily = serifFont)
                            Spacer(Modifier.height(4.dp))
                            val displaySubtitle = if (isDeveloperCard) "Klik untuk lihat anggota >>" else item.subtitle
                            Text(displaySubtitle, color = if(isDeveloperCard) themeColor else Color.Gray, fontSize = 10.sp, fontFamily = serifFont, lineHeight = 14.sp)
                        }
                    }
                }
            }
        }
    }

    if (showDeveloperDialog) {
        Dialog(onDismissRequest = { showDeveloperDialog = false }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A).copy(alpha = 0.95f)),
                border = BorderStroke(1.dp, themeColor)
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Person, null, tint = themeColor, modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("TIM PENGEMBANG", fontFamily = serifFont, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = themeColor, letterSpacing = 2.sp)
                    Spacer(modifier = Modifier.height(20.dp))

                    DeveloperNameRow("1. CIKAL AGUSTIAN S (10123153)", "Lead Developer")
                    DeveloperNameRow("2. YUANDA RIZKI (10123172)", "UI Designer")
                    DeveloperNameRow("3. MALVIN ABRAR (10123159)", "Data Analyst")
                    DeveloperNameRow("4. MUHAMMAD REVAN (10123141)", "Tester")

                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = { showDeveloperDialog = false }, colors = ButtonDefaults.buttonColors(containerColor = themeColor), shape = RoundedCornerShape(50), modifier = Modifier.fillMaxWidth().height(48.dp)) {
                        Text("KEREN!", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun DeveloperNameRow(name: String, role: String) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(role, color = Color.Gray, fontSize = 10.sp)
        Divider(color = Color.White.copy(alpha = 0.1f), modifier = Modifier.padding(top = 4.dp, start = 40.dp, end = 40.dp))
    }
}