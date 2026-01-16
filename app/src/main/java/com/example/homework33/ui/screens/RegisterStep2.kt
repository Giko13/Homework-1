package com.example.homework33.ui.screens
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.homework33.R
import com.example.homework33.ui.components.CustomTextField
import com.example.homework33.ui.components.PrimaryButton

@Composable
fun RegisterStep2(navController: NavController) {
    var username by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .statusBarsPadding()
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_back),
            contentDescription = null,
            modifier = Modifier.clickable { navController.popBackStack() }
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Register", fontSize = 32.sp, fontWeight = FontWeight.Light)
        Spacer(modifier = Modifier.height(32.dp))
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            CustomTextField(value = username, onValueChange = { username = it }, placeholder = "Username")
            PrimaryButton(text = "Sign up", onClick = { })
            Text(
                text = "By signing up, you agree to Photo's Terms of Service and Privacy Policy.",
                fontSize = 13.sp,
                lineHeight = 18.sp
            )
        }
    }
}