// MainActivity.kt

package com.example.tugaspendaftaran

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tugaspendaftaran.screen.DetailPage
import com.example.tugaspendaftaran.screen.LoginPage
import com.example.tugaspendaftaran.screen.RegistrationPage
import com.example.tugaspendaftaran.ui.theme.TugaspendaftaranTheme


//commit baru

object AppData {
    var registeredNim: String? = null
    var registeredNama: String? = null
    var registeredEmail: String? = null
    var registeredPassword: String? = null
    var registeredAlamat: String? = null
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TugaspendaftaranTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginPage(
                // Ubah onLoginClick jadi onLoginSuccess
                onLoginSuccess = { email, password ->
                    // Cek data login dengan data yang udah didaftarin
                    if (email == AppData.registeredEmail && password == AppData.registeredPassword) {
                        navController.navigate("detail/${AppData.registeredNim}/${AppData.registeredNama}/${AppData.registeredEmail}/${AppData.registeredPassword}/${AppData.registeredAlamat}")
                    }
                },
                onRegisterClick = { navController.navigate("registration") }
            )
        }
        composable("registration") {
            RegistrationPage(
                onRegisterSuccess = { nim, nama, email, password, alamat ->
                    // Simpan data ke AppData
                    AppData.registeredNim = nim
                    AppData.registeredNama = nama
                    AppData.registeredEmail = email
                    AppData.registeredPassword = password
                    AppData.registeredAlamat = alamat

                    navController.navigate("detail/$nim/$nama/$email/$password/$alamat")
                }
            )
        }
        composable("detail/{nim}/{nama}/{email}/{password}/{alamat}") { backStackEntry ->
            val nim = backStackEntry.arguments?.getString("nim") ?: ""
            val nama = backStackEntry.arguments?.getString("nama") ?: ""
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val password = backStackEntry.arguments?.getString("password") ?: ""
            val alamat = backStackEntry.arguments?.getString("alamat") ?: ""
            DetailPage(
                nim = nim,
                nama = nama,
                email = email,
                alamat = alamat,
                onLogoutClick = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
    }
}