package com.example.summery8.presentation
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.summery8.R
import com.example.summery8.presentation.components.ChatItem

@Composable
fun ChatScreen(viewModel: ChatViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
    var isClicked by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isClicked) 0.8f else 1f,
        animationSpec = spring(dampingRatio = 0.5f),
        label = "scale"
    )
    val rotation by animateFloatAsState(
        targetValue = if (isClicked) 180f else 0f,
        animationSpec = spring(dampingRatio = 0.5f),
        label = "rotation"
    )
    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF222B3A)) {
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(painterResource(R.drawable.ic_heart), null, tint = Color.Gray) })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(painterResource(R.drawable.ic_home), null, tint = Color.Gray) })
                NavigationBarItem(selected = true, onClick = {}, icon = { Icon(painterResource(R.drawable.ic_messages), null, tint = Color(0xFF76E2A3)) })
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFF1B202D))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = { viewModel.onSearchQueryChange(it) },
                    modifier = Modifier.weight(1f).height(50.dp),
                    placeholder = { Text("Search", color = Color.Gray) },
                    leadingIcon = { Icon(painterResource(R.drawable.ic_google_logo), null, tint = Color.Unspecified) },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color(0xFF2B3344),
                        focusedContainerColor = Color(0xFF2B3344),
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    )
                )
                Spacer(Modifier.width(12.dp))
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .scale(scale)
                        .graphicsLayer { rotationZ = rotation }
                        .background(Color(0xFF76E2A3), RoundedCornerShape(12.dp))
                        .clickable { isClicked = !isClicked },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(painterResource(R.drawable.ic_filter_settings), null, tint = Color.Black)
                }
            }
            LazyColumn {
                items(state.chats) { user ->
                    ChatItem(user = user)
                }
            }
        }
    }
}