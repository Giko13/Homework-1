package com.example.summery8.presentation.components
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.summery8.R
import com.example.summery8.domain.model.ChatUser

@Composable
fun ChatItem(user: ChatUser) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = user.image.takeIf { !it.isNullOrEmpty() } ?: "https://via.placeholder.com/150",
            contentDescription = null,
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
        ) {
            Text(text = user.owner, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (user.lastMessageType == "voice") {
                    Icon(painterResource(R.drawable.ic_msg_voice), null, modifier = Modifier.size(14.dp), tint = Color.Gray)
                    Spacer(Modifier.width(4.dp))
                    Text(text = "Sent a voice message", color = Color.Gray, fontSize = 14.sp)
                } else if (user.lastMessageType == "file") {
                    Icon(painterResource(R.drawable.ic_msg_file), null, modifier = Modifier.size(14.dp), tint = Color.Gray)
                    Spacer(Modifier.width(4.dp))
                    Text(text = "Sent an attachment", color = Color.Gray, fontSize = 14.sp)
                } else {
                    Text(text = user.lastMessage, color = Color.Gray, fontSize = 14.sp, maxLines = 1)
                }
            }
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(text = user.lastActive, color = Color.Gray, fontSize = 12.sp)
            if (user.unreadMessages > 0) {
                Box(
                    modifier = Modifier.padding(top = 4.dp).size(20.dp).background(Color(0xFF76E2A3), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = user.unreadMessages.toString(), color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}