package com.betblocker.betblocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import kotlinx.coroutines.launch
import com.betblocker.betblocker.R
import com.betblocker.betblocker.navigation.NavRoutes
import com.betblocker.betblocker.utils.UserSession

// ==========================================
// MAIN ROUTER (SATPAM)
// ==========================================
@Composable
fun HomeScreen(navController: NavController) {
    val role = UserSession.currentRole.ifEmpty { "WARRIOR" }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val serifFont = FontFamily.Serif

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color(0xFF1A1A1A).copy(alpha = 0.95f),
                modifier = Modifier.width(300.dp),
                drawerShape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp)
            ) {
                Column(modifier = Modifier.fillMaxHeight().padding(horizontal = 16.dp)) {
                    Spacer(modifier = Modifier.height(60.dp))
                    Text("MENU UTAMA", color = Color.White, fontWeight = FontWeight.Bold, fontFamily = serifFont, letterSpacing = 2.sp, modifier = Modifier.padding(start = 12.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Divider(color = Color.White.copy(alpha = 0.2f))
                    Spacer(modifier = Modifier.height(16.dp))

                    NavigationDrawerItem(
                        label = { Text("About Role", color = Color.White) },
                        selected = false,
                        onClick = { scope.launch { drawerState.close() }; navController.navigate(NavRoutes.AboutRole.route) },
                        icon = { Icon(Icons.Default.Person, null, tint = Color.White) },
                        colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent)
                    )
                    NavigationDrawerItem(
                        label = { Text("About App", color = Color.White) },
                        selected = false,
                        onClick = { scope.launch { drawerState.close() }; navController.navigate("about_app") },
                        icon = { Icon(Icons.Default.Info, null, tint = Color.White) },
                        colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent)
                    )

                    Spacer(modifier = Modifier.weight(1f))
                    Divider(color = Color.White.copy(alpha = 0.2f))

                    NavigationDrawerItem(
                        label = { Text("Logout", color = Color(0xFFFF5252), fontWeight = FontWeight.Bold) },
                        selected = false,
                        onClick = { scope.launch { drawerState.close() }; navController.navigate(NavRoutes.Login.route) { popUpTo(0) { inclusive = true } } },
                        icon = { Icon(Icons.Default.ExitToApp, null, tint = Color(0xFFFF5252)) },
                        colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = Color.Transparent),
                        modifier = Modifier.padding(bottom = 32.dp)
                    )
                }
            }
        }
    ) {
        // --- PANGGIL FILE TERPISAH DI SINI ---
        if (role == "WARRIOR") {
            HomeScreenWarrior(navController, drawerState, scope)
        } else {
            HomeScreenGuardian(navController, drawerState, scope, role)
        }
    }
}

// ==========================================
// SHARED COMPONENTS (KOMPONEN BERSAMA)
// ==========================================

@Composable
fun BaseHomeUI(
    navController: NavController,
    drawerState: DrawerState,
    scope: kotlinx.coroutines.CoroutineScope,
    backgroundImage: Int,
    themeColor: Color,
    roleIcon: String,
    rankName: String,
    content: @Composable ColumnScope.() -> Unit
) {
    var showChatDialog by remember { mutableStateOf(false) }
    val serifFont = FontFamily.Serif
    val glassBorder = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
    val glassColor = Color.White.copy(alpha = 0.1f)

    Box(modifier = Modifier.fillMaxSize()) {
        Image(painter = painterResource(id = backgroundImage), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.3f)))

        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            Text("BET BLOCKER", color = Color.White, fontSize = 28.sp, fontFamily = serifFont, fontWeight = FontWeight.Bold, letterSpacing = 6.sp)
            Spacer(modifier = Modifier.height(30.dp))

            // SAFE BROWSER (SHARED)
            Card(
                modifier = Modifier.fillMaxWidth().height(56.dp).clickable { navController.navigate(NavRoutes.Browse.route) },
                shape = RoundedCornerShape(50),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.15f)),
                border = glassBorder
            ) {
                Row(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Search, contentDescription = null, tint = Color.White.copy(alpha = 0.7f))
                    Spacer(Modifier.width(12.dp))
                    Text("Cari situs di Safe Browser...", color = Color.White.copy(alpha = 0.6f), fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // RANK HEADER (SHARED)
            Card(
                modifier = Modifier.fillMaxWidth().height(80.dp),
                colors = CardDefaults.cardColors(containerColor = glassColor),
                shape = RoundedCornerShape(20.dp),
                border = glassBorder
            ) {
                Row(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("RANK SAAT INI", fontSize = 10.sp, color = Color.White.copy(alpha = 0.6f), fontWeight = FontWeight.Bold)
                        Text(rankName, fontSize = 20.sp, color = themeColor, fontWeight = FontWeight.Black, fontFamily = serifFont)
                    }
                    Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(Color.White.copy(alpha=0.2f)), contentAlignment = Alignment.Center) {
                        Text(roleIcon, fontSize = 20.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ISI KONTEN UNIK (WARRIOR / GUARDIAN)
            content()

            Spacer(modifier = Modifier.height(100.dp))
        }

        StickyBottomChatButton(showChatDialog = { showChatDialog = true })
        TopNavBar(
            onMenuClick = { scope.launch { drawerState.open() } },
            onProfileClick = { navController.navigate(NavRoutes.Profile.route) }
        )
    }

    if (showChatDialog) {
        ChatLoginDialog(themeColor, { showChatDialog = false }, { name ->
            UserSession.nickname = name
            showChatDialog = false
            navController.navigate(NavRoutes.Chat.route)
        })
    }
}

// PERBAIKAN DI SINI: Tambah parameter 'modifier'
@Composable
fun StatCard(
    label: String,
    value: String,
    subLabel: String,
    themeColor: Color,
    modifier: Modifier = Modifier // Default kosong biar gak error
) {
    // Gunakan modifier yang dikirim (bisa berisi .weight, bisa tidak)
    Card(
        modifier = modifier.height(140.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f)),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
    ) {
        Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
            Text(label, fontSize = 11.sp, color = Color.White.copy(alpha = 0.6f))
            Text(value, fontSize = 48.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            Text(subLabel, fontSize = 10.sp, color = Color.White)
        }
    }
}

@Composable
fun ActionButton(title: String, subtitle: String, color: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxWidth().height(100.dp).clip(RoundedCornerShape(24.dp))
            .background(Brush.horizontalGradient(listOf(color, color.copy(alpha = 0.6f))))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(title, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, fontFamily = FontFamily.Serif)
            Text(subtitle, fontSize = 10.sp, color = Color.White.copy(alpha = 0.7f), letterSpacing = 2.sp)
        }
    }
}

@Composable
fun StickyBottomChatButton(showChatDialog: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
        Box(
            modifier = Modifier.padding(bottom = 24.dp).fillMaxWidth(0.5f).height(48.dp)
                .clip(RoundedCornerShape(50)).background(Color.Black.copy(alpha = 0.6f))
                .clickable { showChatDialog() }.then(Modifier.background(Color.White.copy(alpha = 0.1f))),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Send, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(8.dp))
                Text("GLOBAL CHAT", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun TopNavBar(onMenuClick: () -> Unit, onProfileClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Row(modifier = Modifier.fillMaxWidth().padding(top = 48.dp, start = 20.dp, end = 20.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onMenuClick, modifier = Modifier.background(Color.White.copy(0.1f), CircleShape)) {
                Icon(Icons.Default.Menu, null, tint = Color.White)
            }
            Box(modifier = Modifier.size(40.dp).background(Color.White.copy(0.1f), CircleShape).clickable { onProfileClick() }, contentAlignment = Alignment.Center) {
                Icon(Icons.Default.AccountCircle, null, tint = Color.White, modifier = Modifier.size(28.dp))
            }
        }
    }
}

@Composable
fun ChatLoginDialog(themeColor: Color, onDismiss: () -> Unit, onLogin: (String) -> Unit) {
    var name by remember { mutableStateOf("") }
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A).copy(alpha = 0.95f)), border = BorderStroke(1.dp, themeColor.copy(alpha = 0.6f))) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("IDENTITAS RAHASIA", fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = themeColor, letterSpacing = 1.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Masukkan nama samaran untuk bergabung di Global Chat.", textAlign = TextAlign.Center, color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp, fontFamily = FontFamily.Serif)
                Spacer(modifier = Modifier.height(24.dp))
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nama Samaran", color = Color.White.copy(alpha = 0.6f)) }, singleLine = true, colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = themeColor, unfocusedBorderColor = Color.White.copy(alpha = 0.3f), cursorColor = themeColor, focusedLabelColor = themeColor, unfocusedLabelColor = Color.White.copy(alpha = 0.6f)), modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = { if (name.isNotEmpty()) onLogin(name) }, modifier = Modifier.fillMaxWidth().height(48.dp), colors = ButtonDefaults.buttonColors(containerColor = themeColor), shape = RoundedCornerShape(50)) {
                    Text("MASUK", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}