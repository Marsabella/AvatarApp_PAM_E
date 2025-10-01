package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.AndroidAppUITheme

@Composable
fun ProfileScreen() {
    val firstName = "John"
    val lastName = "Doe"
    val username = "johndoe"
    val email = "john.doe@example.com"
    val password = "password123" // In a real app, never display password
    val phoneNumber = "081234567890"
    val address = "Jl. Contoh No. 123, Jakarta"
    val dateOfBirth = "01/01/1990"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Profil Pengguna",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(24.dp))

        ProfileInfoRow(icon = Icons.Default.Person, label = "Nama Lengkap", value = "$firstName $lastName")
        ProfileInfoRow(icon = Icons.Default.Person, label = "Nama Pengguna", value = username)
        ProfileInfoRow(icon = Icons.Default.Email, label = "Email", value = email)
        ProfileInfoRow(icon = Icons.Default.Phone, label = "Nomor Telepon", value = phoneNumber)
        ProfileInfoRow(label = "Alamat", value = address)
        ProfileInfoRow(label = "Tanggal Lahir", value = dateOfBirth)
        ProfileInfoRow(label = "Kata Sandi", value = "********")

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                // Handle logout action here
                println("Logout diklik")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Text("Logout", color = Color.White)
        }
    }
}

@Composable
fun ProfileInfoRow(icon: androidx.compose.ui.graphics.vector.ImageVector? = null, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = label, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(8.dp))
        }
        Column {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(text = value, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    AndroidAppUITheme {
        ProfileScreen()
    }
}
