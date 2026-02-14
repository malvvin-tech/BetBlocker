package com.betblocker.betblocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.betblocker.betblocker.R
import com.betblocker.betblocker.navigation.NavRoutes
import com.betblocker.betblocker.utils.UserSession

@Composable
fun AssessmentScreen(navController: NavController) {
    val calmGreen = Color(0xFF235842)
    val serifFont = FontFamily.Serif

    var showSkillDialog by remember { mutableStateOf(false) }
    var showHiddenJobPopup by remember { mutableStateOf(false) }
    var showMainRolePopup by remember { mutableStateOf(false) }

    var selectedRoleTitle by remember { mutableStateOf("") }
    var selectedRoleDesc by remember { mutableStateOf("") }
    var selectedRoleColor by remember { mutableStateOf(Color.White) }
    var selectedRoleCode by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.leaves_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)))

        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            Text(
                text = "BET BLOCKER",
                color = Color.White,
                fontSize = 36.sp,
                fontFamily = serifFont,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp
            )
            Spacer(modifier = Modifier.weight(1f))

            // MAIN CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(25.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f)),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "ASSESSMENT DIRI",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = serifFont,
                        color = Color.White,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Apa anda sedang membutuhkan bantuan untuk melepas dari kecanduan judi online?",
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        fontFamily = serifFont,
                        color = Color.White.copy(alpha = 0.9f),
                        lineHeight = 22.sp
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    // TOMBOL WARRIOR
                    Button(
                        onClick = {
                            selectedRoleTitle = "THE WARRIOR"
                            selectedRoleDesc = "Pejuang tangguh yang berani melawan hawa nafsu diri sendiri. Jalanmu sunyi, tapi mulia.\n\nFokus utamamu adalah: BERTAHAN & PULIH."
                            selectedRoleColor = Color(0xFFD32F2F)
                            selectedRoleCode = "WARRIOR"
                            showMainRolePopup = true
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = calmGreen)
                    ) {
                        Text("Ya, saya ingin berhenti", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    // TOMBOL GUARDIAN
                    OutlinedButton(
                        onClick = {
                            selectedRoleTitle = "THE GUARDIAN"
                            selectedRoleDesc = "Penjaga digital yang bersumpah membersihkan internet dari racun judi. Matamu tajam, laporanmu adalah senjata.\n\nFokus utamamu adalah: MELINDUNGI & MEMBASMI."
                            selectedRoleColor = Color(0xFF1976D2)
                            selectedRoleCode = "GUARDIAN"
                            showMainRolePopup = true
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.5f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                    ) {
                        Text("Tidak, saya ingin memberantas", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(24.dp))

                    // HIDDEN JOBS LINK
                    Text(
                        text = "Saya mempunyai keahlian khusus",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontFamily = serifFont,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier.clickable { showSkillDialog = true }
                    )
                }
            }
            Spacer(modifier = Modifier.weight(1f))
        }

        // 1. POP UP UTAMA (WARRIOR / GUARDIAN)
        if (showMainRolePopup) {
            Dialog(onDismissRequest = { showMainRolePopup = false }) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A).copy(alpha = 0.95f)),
                    border = BorderStroke(1.dp, selectedRoleColor)
                ) {
                    Column(
                        modifier = Modifier.padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .background(selectedRoleColor.copy(alpha = 0.2f), RoundedCornerShape(50)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if(selectedRoleCode == "WARRIOR") "⚔️" else "🛡️",
                                fontSize = 40.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                        Text(
                            text = "ROLE SELECTED:",
                            color = Color.Gray,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp
                        )
                        Text(
                            text = selectedRoleTitle,
                            color = selectedRoleColor,
                            fontSize = 28.sp,
                            fontFamily = serifFont,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = selectedRoleDesc,
                            color = Color.White.copy(alpha = 0.9f),
                            textAlign = TextAlign.Center,
                            lineHeight = 22.sp,
                            fontFamily = serifFont
                        )
                        Spacer(modifier = Modifier.height(32.dp))
                        Button(
                            onClick = {
                                // [PENTING] SIMPAN KE DATABASE -> LANGSUNG KE HOME
                                UserSession.saveRoleToDb(selectedRoleCode)
                                showMainRolePopup = false
                                navController.navigate(NavRoutes.Home.route) {
                                    popUpTo(NavRoutes.Assessment.route) { inclusive = true }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = selectedRoleColor),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Text("TERIMA TAKDIR", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // 2. DIALOG PILIHAN KEAHLIAN
        if (showSkillDialog) {
            Dialog(onDismissRequest = { showSkillDialog = false }) {
                Card(
                    shape = RoundedCornerShape(25.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E).copy(alpha = 0.95f)),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Pilih Keahlian Anda", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp, fontFamily = serifFont)
                        Spacer(modifier = Modifier.height(24.dp))

                        SkillOptionButton("Psikolog & Psikiater") {
                            selectedRoleTitle = "THE SAINT"
                            selectedRoleDesc = "Selamat datang wahai SAINT, banyak pejuang perlu bantuan anda untuk memulihkan jiwa mereka."
                            selectedRoleColor = Color(0xFFE91E63)
                            selectedRoleCode = "THE SAINT"
                            showSkillDialog = false
                            showHiddenJobPopup = true
                        }
                        SkillOptionButton("Ahli Keuangan") {
                            selectedRoleTitle = "THE STRATEGIST"
                            selectedRoleDesc = "Selamat datang THE STRATEGIST, banyak warrior menyepelekan uang. Tolong buat strategi untuk mengatur mereka semua."
                            selectedRoleColor = Color(0xFFFFD700)
                            selectedRoleCode = "THE STRATEGIST"
                            showSkillDialog = false
                            showHiddenJobPopup = true
                        }
                        SkillOptionButton("Influencer") {
                            selectedRoleTitle = "THE SCHOLAR"
                            selectedRoleDesc = "Selamat datang THE SCHOLAR. Suara anda adalah senjata. Edukasi para warrior dan sebarkan kebenaran."
                            selectedRoleColor = Color(0xFF9C27B0)
                            selectedRoleCode = "THE SCHOLAR"
                            showSkillDialog = false
                            showHiddenJobPopup = true
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        TextButton(onClick = { showSkillDialog = false }) {
                            Text("Batal", color = Color.Gray)
                        }
                    }
                }
            }
        }

        // 3. DIALOG WELCOME HIDDEN JOB
        if (showHiddenJobPopup) {
            Dialog(onDismissRequest = {}) {
                Card(
                    shape = RoundedCornerShape(25.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.9f)),
                    border = BorderStroke(1.dp, selectedRoleColor)
                ) {
                    Column(
                        modifier = Modifier.padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("👑", fontSize = 40.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "HIDDEN JOB UNLOCKED!",
                            color = selectedRoleColor,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = selectedRoleTitle,
                            color = Color.White,
                            fontSize = 28.sp,
                            fontFamily = serifFont,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = selectedRoleDesc,
                            color = Color.White.copy(alpha = 0.9f),
                            textAlign = TextAlign.Center,
                            lineHeight = 24.sp,
                            fontFamily = serifFont
                        )
                        Spacer(modifier = Modifier.height(32.dp))
                        Button(
                            onClick = {
                                // [PENTING] SIMPAN KE DATABASE
                                UserSession.saveRoleToDb(selectedRoleCode)
                                showHiddenJobPopup = false
                                navController.navigate(NavRoutes.Home.route) {
                                    popUpTo(NavRoutes.Assessment.route) { inclusive = true }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = selectedRoleColor),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Text("TERIMA MISI", color = if(selectedRoleCode == "THE STRATEGIST") Color.Black else Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SkillOptionButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.1f)),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
    ) {
        Text(text, color = Color.White, fontWeight = FontWeight.Medium)
    }
}