package com.example.homework38.presentation.registration
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.homework38.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(viewModel: RegistrationViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    val fieldValues = remember { mutableStateMapOf<Int, String>() }

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val gradient = Brush.linearGradient(
                colors = listOf(Color(0xFF6EC5F8), Color(0xFF85E0A3)),
                start = Offset(0f, size.height),
                end = Offset(size.width, 0f)
            )
            drawRect(brush = gradient)
        }

        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painter = painterResource(id = R.drawable.ic_e_auth), contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "E AUTH", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                }
                Text(text = "Register", color = Color.Blue, fontSize = 20.sp)
            }

            if (uiState.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else if (uiState.error != null) {
                Text(text = uiState.error!!, color = MaterialTheme.colorScheme.error)
            } else {
                LazyColumn(modifier = Modifier.weight(1f).padding(horizontal = 16.dp)) {
                    items(uiState.fieldGroups) { group ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                group.forEach { field ->
                                    if (field.isActive) {
                                        when (field.fieldType) {
                                            "input" -> {
                                                OutlinedTextField(
                                                    value = fieldValues[field.fieldId] ?: "",
                                                    onValueChange = { fieldValues[field.fieldId] = it },
                                                    label = { Text(field.hint) },
                                                    modifier = Modifier.fillMaxWidth(),
                                                    keyboardOptions = KeyboardOptions(
                                                        keyboardType = when(field.keyboard) {
                                                            "number" -> KeyboardType.Number
                                                            "email" -> KeyboardType.Email
                                                            "password" -> KeyboardType.Password
                                                            else -> KeyboardType.Text
                                                        }
                                                    ),
                                                    visualTransformation = if (field.keyboard == "password") PasswordVisualTransformation() else VisualTransformation.None,
                                                    trailingIcon = {
                                                        val iconRes = getIconResource(field.icon)
                                                        if (iconRes != null) {
                                                            Icon(painter = painterResource(id = iconRes), contentDescription = null)
                                                        }
                                                    },
                                                    colors = OutlinedTextFieldDefaults.colors(
                                                        focusedBorderColor = Color.Transparent,
                                                        unfocusedBorderColor = Color.Transparent
                                                    )
                                                )
                                                if (group.last() != field) {
                                                   Divider(color = Color.LightGray, thickness = 1.dp)
                                                }
                                            }
                                            "chooser" -> {
                                                Button(onClick = { /* TODO: show chooser dialog */ }) {
                                                    Text(text = fieldValues[field.fieldId] ?: field.hint)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Button(
                    onClick = { viewModel.onRegister(fieldValues) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B63FF))
                ) {
                    Text(text = "Register ->", modifier = Modifier.padding(8.dp))
                }
            }
        }
    }
}

@Composable
fun getIconResource(iconName: String): Int? {
    return when (iconName) {
        "icon_person" -> R.drawable.ic_person
        "icon_email" -> R.drawable.ic_email
        "icon_phone" -> R.drawable.ic_phone
        "icon_birthday" -> R.drawable.ic_birthday
        "icon_gender" -> R.drawable.ic_gender
        "icon_pin" -> R.drawable.ic_pin
        else -> null
    }
}
