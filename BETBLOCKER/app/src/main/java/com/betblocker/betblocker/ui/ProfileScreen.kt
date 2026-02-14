package com.betblocker.betblocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.betblocker.betblocker.R
import com.betblocker.betblocker.utils.UserSession

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {
    // 1. STATE DATA USER (Sekarang Email juga jadi State biar bisa berubah)
    var currentNickname by remember { mutableStateOf(UserSession.nickname.ifEmpty { "Pejuang" }) }
    var currentEmail by remember { mutableStateOf("user@betblocker.com") } // Default Email
    val role = UserSession.currentRole.ifEmpty { "WARRIOR" }

    // State untuk Dialog Edit
    var showEditDialog by remember { mutableStateOf(false) }
    var tempNickname by remember { mutableStateOf(currentNickname) }
    var tempEmail by remember { mutableStateOf(currentEmail) } // Penampung sementara saat ngetik

    val serifFont = FontFamily.Serif

    // Logika Warna Role
    val themeColor = when(role) {
        "WARRIOR" -> Color(0xFFD32F2F)
        "GUARDIAN" -> Color(0xFF1976D2)
        "THE SAINT" -> Color(0xFFE91E63)
        "THE STRATEGIST" -> Color(0xFFFFD700)
        "THE SCHOLAR" -> Color(0xFF9C27B0)
        else -> Color.Gray
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(painter = painterResource(id = R.drawable.leaves_bg), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.85f)))

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("PROFIL SAYA", fontWeight = FontWeight.Bold, fontFamily = serifFont, color = Color.White, letterSpacing = 2.sp) },
                    navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, "Kembali", tint = Color.White) } },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                // FOTO PROFIL
                Box(
                    modifier = Modifier.size(120.dp).border(3.dp, themeColor, CircleShape).padding(4.dp).clip(CircleShape).background(Color(0xFF2C2C2C)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Person, contentDescription = null, modifier = Modifier.size(80.dp), tint = Color.White)
                }

                Spacer(modifier = Modifier.height(24.dp))

                // NAMA USER
                Text(text = currentNickname, fontSize = 28.sp, fontWeight = FontWeight.Bold, fontFamily = serifFont, color = Color.White)

                Spacer(modifier = Modifier.height(12.dp))

                // ROLE BADGE
                Surface(
                    color = themeColor.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, themeColor)
                ) {
                    Text(text = role, fontSize = 14.sp, color = themeColor, fontWeight = FontWeight.Bold, fontFamily = serifFont, modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp), letterSpacing = 1.sp)
                }

                Spacer(modifier = Modifier.height(40.dp))

                // INFO CARD
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        // Tampilkan Email dari State currentEmail
                        InfoRow(label = "Email", value = currentEmail, font = serifFont)
                        Divider(modifier = Modifier.padding(vertical = 16.dp), color = Color.White.copy(alpha = 0.1f))
                        InfoRow(label = "Status", value = "Aktif Berjuang", valueColor = Color.Green, font = serifFont)
                        Divider(modifier = Modifier.padding(vertical = 16.dp), color = Color.White.copy(alpha = 0.1f))
                        InfoRow(label = "Bergabung Sejak", value = "Januari 2026", font = serifFont)
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // TOMBOL EDIT
                Button(
                    onClick = {
                        tempNickname = currentNickname // Reset input ke data asli
                        tempEmail = currentEmail       // Reset input ke data asli
                        showEditDialog = true
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = themeColor)
                ) {
                    Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("EDIT PROFIL", fontWeight = FontWeight.Bold, color = Color.White, fontFamily = serifFont)
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    // --- POP UP EDIT PROFIL (NAMA & EMAIL) ---
    if (showEditDialog) {
        Dialog(onDismissRequest = { showEditDialog = false }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A).copy(alpha = 0.95f)),
                border = BorderStroke(1.dp, themeColor.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("UBAH PROFIL", fontFamily = serifFont, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = themeColor, letterSpacing = 1.sp)
                    Spacer(modifier = Modifier.height(20.dp))

                    // INPUT NAMA
                    OutlinedTextField(
                        value = tempNickname,
                        onValueChange = { tempNickname = it },
                        label = { Text("Nama Panggilan", color = Color.White.copy(alpha = 0.6f)) },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                            focusedBorderColor = themeColor, unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                            cursorColor = themeColor, focusedLabelColor = themeColor, unfocusedLabelColor = Color.White.copy(alpha = 0.6f)
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // INPUT EMAIL (BARU)
                    OutlinedTextField(
                        value = tempEmail,
                        onValueChange = { tempEmail = it },
                        label = { Text("Email", color = Color.White.copy(alpha = 0.6f)) },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                            focusedBorderColor = themeColor, unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                            cursorColor = themeColor, focusedLabelColor = themeColor, unfocusedLabelColor = Color.White.copy(alpha = 0.6f)
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(
                            onClick = { showEditDialog = false },
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, Color.Gray),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray)
                        ) {
                            Text("BATAL", fontWeight = FontWeight.Bold)
                        }

                        Button(
                            onClick = {
                                if (tempNickname.isNotEmpty() && tempEmail.isNotEmpty()) {
                                    UserSession.nickname = tempNickname
                                    currentNickname = tempNickname // Update UI Nama
                                    currentEmail = tempEmail       // Update UI Email
                                    showEditDialog = false
                                }
                            },
                            modifier = Modifier.weight(1f).height(48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = themeColor),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("SIMPAN", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String, valueColor: Color = Color.White, font: FontFamily) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = Color.Gray, fontSize = 14.sp, fontFamily = font)
        Text(text = value, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = valueColor, fontFamily = font)
    }
}