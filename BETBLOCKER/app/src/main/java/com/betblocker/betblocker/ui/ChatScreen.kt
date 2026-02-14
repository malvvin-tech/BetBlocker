package com.betblocker.betblocker.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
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
import com.betblocker.betblocker.utils.UserSession
import java.util.UUID

// Data model chat
data class ChatMessage(
    val id: String,
    val role: String,
    val nickname: String,
    val rank: String, // Untuk Hidden Job, ini akan diabaikan/kosong
    val message: String,
    val isMe: Boolean = false,
    val rankLevel: Int = 1, // 1-10 untuk Warrior/Guardian
    val isHiddenJob: Boolean = false // Penanda Spesial
)

@Composable
fun ChatScreen(navController: NavController) {
    val serifFont = FontFamily.Serif
    var messageText by remember { mutableStateOf("") }
    val chatMessages = remember { mutableStateListOf<ChatMessage>() }
    var showForbiddenAlert by remember { mutableStateOf(false) }

    val myNickname = UserSession.nickname.ifEmpty { "Anonim" }
    val myRole = UserSession.currentRole.ifEmpty { "WARRIOR" }

    // --- INIT DATA DUMMY (FULL RANK & HIDDEN JOBS) ---
    LaunchedEffect(Unit) {
        if (chatMessages.isEmpty()) {
            val dummies = listOf(
                // --- WARRIOR RANKS (1-10) ---
                ChatMessage("w1", "WARRIOR", "PejuangBaru", "NOVICE", "Rank 1: Masih berat banget...", rankLevel = 1),
                ChatMessage("w2", "WARRIOR", "ScoutBoy", "SCOUT", "Rank 2: Mulai terbiasa.", rankLevel = 2),
                ChatMessage("w3", "WARRIOR", "Vanguard_01", "VANGUARD", "Rank 3: Semangat kawan!", rankLevel = 3),
                ChatMessage("w4", "WARRIOR", "KnightRider", "KNIGHT", "Rank 4: Fokus tujuan.", rankLevel = 4),
                ChatMessage("w5", "WARRIOR", "PaladinSuci", "PALADIN", "Rank 5: Cahaya mulai terlihat.", rankLevel = 5),
                ChatMessage("w6", "WARRIOR", "Cmdr_Shepard", "COMMANDER", "Rank 6: Kendalikan dirimu.", rankLevel = 6),
                ChatMessage("w7", "WARRIOR", "HighLord_Z", "HIGHLORD", "Rank 7: Jangan goyah!", rankLevel = 7),
                ChatMessage("w8", "WARRIOR", "TitanArmored", "TITAN", "Rank 8: Kita kuat bersama.", rankLevel = 8),
                ChatMessage("w9", "WARRIOR", "Immortals", "IMMORTAL", "Rank 9: Hampir abadi.", rankLevel = 9),
                ChatMessage("w10", "WARRIOR", "GodHand", "TRANSCENDENCE", "Rank 10: SAYA TELAH MENANG.", rankLevel = 10),

                // --- GUARDIAN RANKS (1-10) ---
                ChatMessage("g1", "GUARDIAN", "WatcherEye", "WATCHER", "Rank 1: Memantau situasi.", rankLevel = 1),
                ChatMessage("g3", "GUARDIAN", "Sentinel_X", "SENTINEL", "Rank 3: Laporan masuk.", rankLevel = 3),
                ChatMessage("g5", "GUARDIAN", "KeeperKey", "KEEPER", "Rank 5: Blokir akses.", rankLevel = 5),
                ChatMessage("g8", "GUARDIAN", "Vindicator", "VINDICATOR", "Rank 8: Musnahkan judol!", rankLevel = 8),
                ChatMessage("g10", "GUARDIAN", "CyberDeity", "DEITY", "Rank 10: INTERNET BERSIH.", rankLevel = 10),

                // --- HIDDEN JOBS (SPECIAL - NO RANK TAG) ---
                ChatMessage("h1", "THE SAINT", "MotherRose", "", "Anakku, sembuhkan lukamu. (Special Pink Bubble)", isHiddenJob = true),
                ChatMessage("h2", "THE STRATEGIST", "MasterPlan", "", "Uangmu adalah pelurumu. Jangan dibuang. (Special Gold Bubble)", isHiddenJob = true),
                ChatMessage("h3", "THE SCHOLAR", "Prof_Logic", "", "Pahami algoritmanya, kau takkan tertipu lagi. (Special Purple Bubble)", isHiddenJob = true)
            )
            chatMessages.addAll(dummies)
        }
    }

    fun sendMessage() {
        if (messageText.isBlank()) return
        if (messageText.lowercase().contains("info link gacor")) {
            showForbiddenAlert = true
            messageText = ""
            return
        }
        val newMessage = ChatMessage(
            id = UUID.randomUUID().toString(),
            role = myRole,
            nickname = myNickname,
            rank = "NOVICE",
            message = messageText,
            isMe = true,
            isHiddenJob = myRole in listOf("THE SAINT", "THE STRATEGIST", "THE SCHOLAR")
        )
        chatMessages.add(newMessage)
        messageText = ""
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(painter = painterResource(id = R.drawable.leaves_bg), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.85f)))

        Column(modifier = Modifier.fillMaxSize()) {
            // HEADER
            Row(
                modifier = Modifier.fillMaxWidth().background(Color(0xFF1A1A1A).copy(alpha = 0.95f)).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, "Back", tint = Color.White) }
                Column(modifier = Modifier.padding(start = 8.dp)) {
                    Text("GLOBAL CHAT", color = Color.White, fontWeight = FontWeight.Bold, fontFamily = serifFont, fontSize = 18.sp, letterSpacing = 2.sp)
                    Text("Masuk sebagai: $myNickname", color = Color.Gray, fontSize = 12.sp, fontFamily = serifFont)
                }
            }

            // LIST CHAT
            LazyColumn(
                modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
                reverseLayout = true
            ) {
                items(chatMessages.reversed()) { chat ->
                    ChatBubbleItem(chat, serifFont)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            // INPUT AREA
            Row(
                modifier = Modifier.fillMaxWidth().background(Color(0xFF121212)).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = messageText,
                    onValueChange = { messageText = it },
                    placeholder = { Text("Ketik pesan...", color = Color.Gray) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.Gray, unfocusedBorderColor = Color.DarkGray,
                        focusedContainerColor = Color(0xFF1E1E1E), unfocusedContainerColor = Color(0xFF1E1E1E)
                    )
                )
                Spacer(modifier = Modifier.width(12.dp))
                IconButton(
                    onClick = { sendMessage() },
                    modifier = Modifier.size(48.dp).background(Color.White.copy(alpha = 0.1f), CircleShape)
                ) {
                    Icon(Icons.Default.Send, null, tint = Color.White)
                }
            }
        }

        if (showForbiddenAlert) {
            ForbiddenAlertOverlay(onDismiss = { showForbiddenAlert = false })
        }
    }
}

@Composable
fun ChatBubbleItem(chat: ChatMessage, font: FontFamily) {
    val isMe = chat.isMe

    // --- LOGIKA WARNA & EFEK VISUAL ---
    val (roleColor, bubbleColor, borderStroke) = when {
        // 1. HIDDEN JOBS (SPECIAL PRIVILEGE)
        chat.isHiddenJob && chat.role == "THE SAINT" -> Triple(
            Color(0xFFE91E63), // Pink Tag
            Color(0xFFE91E63).copy(alpha = 0.15f), // Pink Bubble
            BorderStroke(1.dp, Color(0xFFFF80AB)) // Bright Pink Border
        )
        chat.isHiddenJob && chat.role == "THE STRATEGIST" -> Triple(
            Color(0xFFFFD700), // Gold Tag
            Color(0xFFFFD700).copy(alpha = 0.15f), // Gold Bubble
            BorderStroke(1.dp, Color(0xFFFFE57F)) // Bright Gold Border
        )
        chat.isHiddenJob && chat.role == "THE SCHOLAR" -> Triple(
            Color(0xFF9C27B0), // Purple Tag
            Color(0xFF9C27B0).copy(alpha = 0.15f), // Purple Bubble
            BorderStroke(1.dp, Color(0xFFEA80FC)) // Bright Purple Border
        )

        // 2. WARRIOR RANKS
        chat.role == "WARRIOR" -> {
            val isHighRank = chat.rankLevel >= 8 // Rank 8-10 dapet border
            Triple(
                Color(0xFFD32F2F), // Red Tag
                if(isMe) Color(0xFFD32F2F).copy(alpha=0.8f) else Color(0xFF2C2C2C),
                if(isHighRank) BorderStroke(1.dp, Color(0xFFFF5252)) else null
            )
        }

        // 3. GUARDIAN RANKS
        chat.role == "GUARDIAN" -> {
            val isHighRank = chat.rankLevel >= 8 // Rank 8-10 dapet border
            Triple(
                Color(0xFF1976D2), // Blue Tag
                if(isMe) Color(0xFF1976D2).copy(alpha=0.8f) else Color(0xFF2C2C2C),
                if(isHighRank) BorderStroke(1.dp, Color(0xFF40C4FF)) else null
            )
        }

        else -> Triple(Color.Gray, Color.DarkGray, null)
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (isMe) Alignment.End else Alignment.Start
    ) {
        if (!isMe) {
            // --- HEADER NAMA (TAG KOTAK) ---
            Row(modifier = Modifier.padding(bottom = 4.dp, start = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                // 1. KOTAK ROLE (Selalu Ada)
                Surface(
                    color = roleColor,
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.padding(end = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)) {
                        // Icon Spesial untuk Hidden Job
                        if (chat.isHiddenJob) {
                            val icon = when(chat.role) {
                                "THE SAINT" -> Icons.Default.Favorite
                                "THE STRATEGIST" -> Icons.Default.Star
                                else -> Icons.Default.Info
                            }
                            Icon(icon, null, tint = Color.White, modifier = Modifier.size(10.dp))
                            Spacer(Modifier.width(4.dp))
                        }
                        Text(text = chat.role, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }

                // 2. NAMA USER
                Text(
                    text = chat.nickname,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    fontFamily = font,
                    modifier = Modifier.padding(end = 6.dp)
                )

                // 3. KOTAK RANK (HANYA UNTUK WARRIOR & GUARDIAN)
                if (!chat.isHiddenJob) {
                    Surface(
                        color = Color.Transparent,
                        shape = RoundedCornerShape(4.dp),
                        border = BorderStroke(1.dp, roleColor.copy(alpha = 0.8f))
                    ) {
                        Text(
                            text = chat.rank,
                            color = roleColor,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }

        // --- BUBBLE CHAT ---
        Card(
            shape = if (isMe) RoundedCornerShape(16.dp, 16.dp, 4.dp, 16.dp) else RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp),
            colors = CardDefaults.cardColors(containerColor = bubbleColor),
            border = borderStroke, // Border spesial untuk High Rank / Hidden Job
            modifier = Modifier.widthIn(max = 300.dp)
        ) {
            Text(
                text = chat.message,
                color = Color.White,
                fontSize = 14.sp,
                fontFamily = font,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}

@Composable
fun ForbiddenAlertOverlay(onDismiss: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition()
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 1.1f,
        animationSpec = infiniteRepeatable(animation = tween(500, easing = FastOutSlowInEasing), repeatMode = RepeatMode.Reverse)
    )

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier
                .scale(scale)
                .background(Color(0xFFB00020), shape = RoundedCornerShape(24.dp))
                .border(2.dp, Color.Red, RoundedCornerShape(24.dp))
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Warning, contentDescription = null, tint = Color.White, modifier = Modifier.size(48.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text("JAGA UCAPANMU!", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Tolong jaga ucapan dan tangan mu anak muda.\nTidak lucu pejuang yang gugur akibat perbuatan bodoh nya sendiri.", color = Color.White, textAlign = TextAlign.Center, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = Color.Black.copy(alpha = 0.3f)), shape = RoundedCornerShape(50)) {
                    Text("SAYA MENGERTI", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}