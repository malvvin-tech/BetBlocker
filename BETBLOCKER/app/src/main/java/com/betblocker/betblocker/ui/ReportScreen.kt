package com.betblocker.betblocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.betblocker.betblocker.R
import com.betblocker.betblocker.data.BlockedSite
import com.betblocker.betblocker.utils.UserSession

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(navController: NavController) {
    val serifFont = FontFamily.Serif
    var linkTarget by remember { mutableStateOf("") }
    var showSuccessDialog by remember { mutableStateOf(false) }

    // AMBIL DATA & HITUNG JUMLAHNYA
    var reportHistory by remember { mutableStateOf(UserSession.getReportHistory()) }
    val totalReports = reportHistory.size // INI ANGKA TOTALNYA

    val themeColor = Color(0xFF1976D2)

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.leaves_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.85f)))

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("LAPOR TARGET", fontWeight = FontWeight.Bold, fontFamily = serifFont, color = Color.White, letterSpacing = 2.sp) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, "Kembali", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // BAGIAN ATAS: INPUT
                item {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Icon(Icons.Default.Warning, null, tint = Color(0xFFFF5252), modifier = Modifier.size(60.dp))
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Temukan situs judi? Lapor segera!", color = Color.White.copy(alpha = 0.8f), fontFamily = serifFont, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(32.dp))

                        Card(
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(24.dp)) {
                                Text("Link / Kata Kunci Situs", color = themeColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = linkTarget,
                                    onValueChange = { linkTarget = it },
                                    placeholder = { Text("Contoh: zeus88", color = Color.Gray) },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                                        focusedBorderColor = themeColor, unfocusedBorderColor = Color.White.copy(alpha = 0.3f)
                                    ),
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Done)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(32.dp))

                        Button(
                            onClick = {
                                if (linkTarget.isNotEmpty()) {
                                    UserSession.guardianExp += 10
                                    UserSession.addBlockedSite(linkTarget)
                                    showSuccessDialog = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = themeColor)
                        ) {
                            Text("MUSNAHKAN TARGET", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 16.sp)
                        }

                        Spacer(modifier = Modifier.height(40.dp))

                        // --- PEMBATAS DENGAN COUNTER ANGKA ---
                        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Divider(modifier = Modifier.weight(1f), color = Color.White.copy(alpha = 0.2f))
                            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 12.dp)) {
                                Text("RIWAYAT LAPORAN", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                // INI DIA ANGKANYA YANG MUNCUL
                                Text("$totalReports LINK", color = themeColor, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                            }
                            Divider(modifier = Modifier.weight(1f), color = Color.White.copy(alpha = 0.2f))
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }

                // LIST RIWAYAT
                if (reportHistory.isEmpty()) {
                    item {
                        Text(
                            "Belum ada laporan.\nAngka '0' bukanlah aib, tapi awal perjuangan.",
                            color = Color.Gray,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(20.dp),
                            lineHeight = 18.sp
                        )
                    }
                } else {
                    items(reportHistory) { site ->
                        HistoryItemCard(site, themeColor)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }

                item { Spacer(modifier = Modifier.height(40.dp)) }
            }
        }
    }

    if (showSuccessDialog) {
        Dialog(onDismissRequest = {
            showSuccessDialog = false
            reportHistory = UserSession.getReportHistory()
            linkTarget = ""
        }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A).copy(alpha = 0.95f)),
                border = BorderStroke(1.dp, Color.Green)
            ) {
                Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.CheckCircle, null, tint = Color.Green, modifier = Modifier.size(60.dp))
                    Text("SUKSES!", color = Color.Green, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Situs '$linkTarget' berhasil diblokir.", color = Color.White, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = {
                            showSuccessDialog = false
                            reportHistory = UserSession.getReportHistory()
                            linkTarget = ""
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Green),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("MANTAP", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun HistoryItemCard(site: BlockedSite, themeColor: Color) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red.copy(alpha = 0.7f), modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(site.url, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Pelapor: ${site.username}", color = themeColor, fontSize = 10.sp)
            }
        }
    }
}