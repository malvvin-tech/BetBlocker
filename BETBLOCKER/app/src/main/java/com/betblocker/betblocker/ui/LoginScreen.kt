package com.betblocker.betblocker.ui

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.betblocker.betblocker.R
import com.betblocker.betblocker.navigation.NavRoutes
import com.betblocker.betblocker.utils.UserSession

@Composable
fun LoginScreen(navController: NavController) {
    val context = LocalContext.current
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.leaves_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            Text(
                text = "BET BLOCKER",
                color = Color.White,
                fontSize = 36.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp
            )
            Spacer(modifier = Modifier.weight(1f))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(25.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f)),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                    if (isError) {
                        Text("Username/Password salah!", color = Color.Red, fontSize = 12.sp)
                    }
                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it; isError = false },
                        label = { Text("Username", color = Color.White) },
                        leadingIcon = { Icon(Icons.Default.Person, null, tint = Color.White) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(50),
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it; isError = false },
                        label = { Text("Password", color = Color.White) },
                        leadingIcon = { Icon(Icons.Default.Lock, null, tint = Color.White) },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(50),
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = {
                            if (username.isNotEmpty() && password.isNotEmpty()) {
                                // 1. LOGIN KE DB
                                val user = UserSession.loginFromDb(username, password)

                                if (user != null) {
                                    // 2. SET USERNAME KE SESSION
                                    UserSession.nickname = user.username

                                    // 3. CEK APAKAH SUDAH PUNYA ROLE?
                                    if (user.role.isNullOrEmpty()) {
                                        // BELUM PUNYA -> KE ASSESSMENT
                                        navController.navigate(NavRoutes.Assessment.route)
                                    } else {
                                        // SUDAH PUNYA -> LOAD ROLE -> LANGSUNG HOME
                                        UserSession.currentRole = user.role
                                        navController.navigate(NavRoutes.Home.route) {
                                            popUpTo(NavRoutes.Login.route) { inclusive = true }
                                        }
                                    }
                                } else {
                                    isError = true
                                    Toast.makeText(context, "Akun tidak ditemukan!", Toast.LENGTH_SHORT).show()
                                }
                            } else {
                                isError = true
                                Toast.makeText(context, "Isi semua data!", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF235842))
                    ) {
                        Text("LOGIN", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            TextButton(onClick = { navController.navigate(NavRoutes.Register.route) }) {
                Text("Belum punya akun? Daftar Sekarang", color = Color.White, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}