package com.example.goldapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.goldapp.Presentation.Navigation.AppState
import com.example.goldapp.Presentation.Shops.Add.Screen.AddJewelleryScreen
import com.example.goldapp.Presentation.User.AllShopUser.Screen.GetAllShopUserScreen
import com.example.goldapp.Presentation.User.SellGold.Screen.SellGoldScreen

import com.example.goldapp.ui.theme.GoldAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GoldAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                 AppState()
                }
            }
        }
    }
}

