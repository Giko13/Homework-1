package com.example.homework36.ui.screen
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.example.homework36.ui.theme.AppTheme
import com.example.homework36.ui.viewmodel.DestinationViewModel

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DestinationScreen(viewModel: DestinationViewModel) {
    val destinations by viewModel.uiState.collectAsState()
    val pagerState = rememberPagerState(pageCount = { destinations.size })

    LaunchedEffect(Unit) { viewModel.loadDestinations() }

    if (destinations.isNotEmpty()) {
        Column(modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background)
            .padding(16.dp)) {
            Box(modifier = Modifier
                .fillMaxWidth()
                .height(450.dp)
                .clip(RoundedCornerShape(32.dp))) {
                HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
                    AsyncImage(
                        model = destinations[page].photo,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Box(modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.Transparent,
                                Color.Black.copy(0.7f)
                            ), startY = 700f
                        )
                    ))
                Row(modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(24.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                    Column {
                        Text(destinations[pagerState.currentPage].title, style = AppTheme.typography.title, color = Color.White)
                        Text(destinations[pagerState.currentPage].location, style = AppTheme.typography.body, color = Color.LightGray)
                    }
                    Text("$${destinations[pagerState.currentPage].price}", style = AppTheme.typography.title, color = Color.White)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Row {
                Text("Overview", style = AppTheme.typography.title, color = AppTheme.colors.textPrimary)
                Spacer(modifier = Modifier.width(16.dp))
                Text("Details", style = AppTheme.typography.body, color = AppTheme.colors.textSecondary, modifier = Modifier.align(Alignment.CenterVertically))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                InfoTag("🕒 8 hours")
                InfoTag("☁️ 16 °C")
                InfoTag("⭐ ${destinations[pagerState.currentPage].stars}")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("This vast area is renowned for its remarkable diversity in terms of topography and climate. It features towering peaks and canyons.", style = AppTheme.typography.body, color = AppTheme.colors.textSecondary)
            Spacer(modifier = Modifier.weight(1f))
            Box(modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(AppTheme.colors.buttonBackground), contentAlignment = Alignment.Center) {
                Text("Book Now ✈️", style = AppTheme.typography.button, color = AppTheme.colors.buttonText)
            }
        }
    }
}

@Composable
fun InfoTag(text: String) {
    Box(modifier = Modifier
        .clip(RoundedCornerShape(12.dp))
        .background(Color(0xFFF5F5F5))
        .padding(horizontal = 12.dp, vertical = 8.dp)) {
        Text(text, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}