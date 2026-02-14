package com.betblocker.betblocker.ui

import android.graphics.Bitmap
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.betblocker.betblocker.R
import com.betblocker.betblocker.utils.UserSession

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrowseScreen(navController: NavController) {
    val serifFont = FontFamily.Serif
    val safeColor = Color(0xFF00C853)

    var urlInput by remember { mutableStateOf("") }
    var currentUrlToLoad by remember { mutableStateOf("https://www.google.com") }
    var isBlocked by remember { mutableStateOf(false) }

    // FUNGSI CEK BLACKLIST (REAL-TIME DARI USER SESSION)
    fun isUrlForbidden(url: String): Boolean {
        return UserSession.blockedSites.any { forbiddenKeyword ->
            url.lowercase().contains(forbiddenKeyword.lowercase())
        }
    }

    fun performSearch() {
        val target = urlInput.trim()
        if (target.isEmpty()) return

        if (isUrlForbidden(target)) {
            isBlocked = true
        } else {
            isBlocked = false
            currentUrlToLoad = if (target.contains(".") && !target.contains(" ")) {
                if (target.startsWith("http")) target else "https://$target"
            } else {
                "https://www.google.com/search?q=${target.replace(" ", "+")}"
            }
            urlInput = ""
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.leaves_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.85f)))

        Column(modifier = Modifier.fillMaxSize()) {
            // HEADER SEARCH
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.6f))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, "Back", tint = Color.White)
                }

                Spacer(modifier = Modifier.width(8.dp))

                OutlinedTextField(
                    value = urlInput,
                    onValueChange = { urlInput = it },
                    placeholder = { Text("Google / URL...", color = Color.Gray, fontSize = 12.sp) },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(50),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                    keyboardActions = KeyboardActions(onGo = { performSearch() }),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = safeColor,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                        focusedContainerColor = Color.Black.copy(alpha = 0.3f),
                        unfocusedContainerColor = Color.Black.copy(alpha = 0.3f)
                    ),
                    trailingIcon = {
                        IconButton(onClick = { performSearch() }) {
                            Icon(Icons.Default.Search, null, tint = safeColor)
                        }
                    }
                )
            }

            // ISI KONTEN (WebView / Blocked)
            Box(modifier = Modifier.fillMaxSize()) {
                if (!isBlocked) {
                    AndroidView(
                        factory = { context ->
                            WebView(context).apply {
                                settings.javaScriptEnabled = true
                                settings.domStorageEnabled = true

                                webViewClient = object : WebViewClient() {
                                    // SATPAM 1: Cek saat user klik link
                                    override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                                        val newUrl = request?.url.toString()
                                        if (isUrlForbidden(newUrl)) {
                                            isBlocked = true
                                            return true // STOP
                                        }
                                        return false // LANJUT
                                    }

                                    // SATPAM 2: Cek saat halaman BARU SAJA mulai loading
                                    override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                                        super.onPageStarted(view, url, favicon)
                                        if (url != null && isUrlForbidden(url)) {
                                            view?.stopLoading() // MATIKAN LOADING SEGERA
                                            isBlocked = true    // TAMPILKAN LAYAR MERAH
                                        }
                                    }

                                    // SATPAM 3: Cek redirect
                                    override fun doUpdateVisitedHistory(view: WebView?, url: String?, isReload: Boolean) {
                                        super.doUpdateVisitedHistory(view, url, isReload)
                                        if (url != null && isUrlForbidden(url)) {
                                            view?.stopLoading()
                                            isBlocked = true
                                        }
                                    }
                                }

                                loadUrl(currentUrlToLoad)
                            }
                        },
                        update = { webView ->
                            if (webView.url != currentUrlToLoad) {
                                webView.loadUrl(currentUrlToLoad)
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    // LAYAR MERAH AKSES DITOLAK
                    BlockedScreenContent(
                        onReset = {
                            isBlocked = false
                            currentUrlToLoad = "https://www.google.com" // Reset balikin ke Google
                            urlInput = ""
                        },
                        serifFont = serifFont
                    )
                }
            }
        }
    }
}

@Composable
fun BlockedScreenContent(onReset: () -> Unit, serifFont: FontFamily) {
    val infiniteTransition = rememberInfiniteTransition()
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.95f))
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(modifier = Modifier.scale(pulseScale)) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = null,
                tint = Color(0xFFFF0000),
                modifier = Modifier.size(80.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "AKSES DITOLAK!",
            color = Color(0xFFFF0000),
            fontSize = 28.sp,
            fontWeight = FontWeight.Black,
            fontFamily = serifFont,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Situs ini terdeteksi dalam BLACKLIST sistem Bet Blocker.",
            color = Color.White,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontFamily = serifFont
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Jangan biarkan satu klik menghancurkan perjuanganmu selama ini.\nKembalilah ke jalan yang benar.",
            color = Color.Gray,
            textAlign = TextAlign.Center,
            fontSize = 12.sp,
            fontFamily = serifFont,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onReset,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00C853)),
            shape = RoundedCornerShape(50),
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("KEMBALI KE ZONA AMAN", color = Color.Black, fontWeight = FontWeight.Bold)
        }
    }
}