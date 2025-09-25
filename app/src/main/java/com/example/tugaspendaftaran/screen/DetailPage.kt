// DetailPage.kt

package com.example.tugaspendaftaran.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tugaspendaftaran.ui.theme.TugaspendaftaranTheme

@Composable
fun DetailPage(
    nim: String,
    nama: String,
    email: String,
    alamat: String,
    onLogoutClick: () -> Unit // Tambahin parameter baru
) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Detail Pendaftaran",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "NIM: $nim")
        Text(text = "Nama: $nama")
        Text(text = "Email: $email")
        Text(text = "Alamat: $alamat")

        Spacer(modifier = Modifier.height(32.dp)) // Jarak antara data dan tombol

        Button(
            onClick = onLogoutClick, // Panggil fungsi onLogoutClick
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("LOGOUT")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailPagePreview() {
    TugaspendaftaranTheme {
        DetailPage(
            nim = "202512345",
            nama = "Izzan Alamsyah",
            email = "izzan@mail.com",
            alamat = "Jakarta",
            onLogoutClick = {}
        )
    }
}