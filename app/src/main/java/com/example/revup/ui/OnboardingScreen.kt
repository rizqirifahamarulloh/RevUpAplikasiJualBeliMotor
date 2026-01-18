package com.example.revup.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(navController: NavHostController) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()

    val onboardingData = listOf(
        OnboardingData("Cari Motor", "Temukan motor impian Anda dengan filter pencarian canggih."),
        OnboardingData("Jual Cepat", "Unggah foto motor Anda dan temukan pembeli dalam sekejap."),
        OnboardingData("Keamanan Terjamin", "Transaksi aman dengan sistem verifikasi dokumen lengkap.")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        // Konten Geser
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(0.8f)
        ) { page ->
            Column(
                modifier = Modifier.fillMaxSize().padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = onboardingData[page].title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2962FF),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = onboardingData[page].description,
                    fontSize = 16.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Indikator dan Tombol
        Column(
            modifier = Modifier.fillMaxWidth().padding(32.dp).weight(0.2f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Dot Indicator
            Row {
                repeat(3) { iteration ->
                    val color = if (pagerState.currentPage == iteration) Color(0xFF2962FF) else Color.LightGray
                    Box(modifier = Modifier.padding(4.dp).clip(CircleShape).background(color).size(10.dp))
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Navigasi Tombol
            Button(
                onClick = {
                    if (pagerState.currentPage < 2) {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                    } else {
                        navController.navigate("login") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2962FF)),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(if (pagerState.currentPage == 2) "Mulai" else "Lanjut")
            }
        }
    }
}

data class OnboardingData(val title: String, val description: String)