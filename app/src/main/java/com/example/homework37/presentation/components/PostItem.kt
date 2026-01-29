package com.example.homework37.presentation.components
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.homework37.domain.model.Post
import com.example.homework37.ui.theme.LocalAppColors
import com.example.homework37.ui.theme.LocalAppTypography

@Composable
fun PostItem(post: Post) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = post.avatarUrl,
                contentDescription = null,
                modifier = Modifier.size(40.dp).clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(start = 8.dp)) {
                Text(text = post.userName, color = LocalAppColors.current.onSurface, style = LocalAppTypography.current.header)
                Text(text = post.date, color = LocalAppColors.current.onSurface.copy(alpha = 0.6f), style = LocalAppTypography.current.body)
            }
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth().height(300.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            items(post.images) { imageUrl ->
                AsyncImage(
                    model = imageUrl,
                    contentDescription = null,
                    modifier = Modifier.fillParentMaxWidth(),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Column(modifier = Modifier.padding(8.dp)) {
            post.description?.let {
                Text(text = it, color = LocalAppColors.current.onSurface, style = LocalAppTypography.current.body)
            }
            Text(
                text = "${post.likesCount} likes",
                color = LocalAppColors.current.onSurface,
                style = LocalAppTypography.current.header,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}