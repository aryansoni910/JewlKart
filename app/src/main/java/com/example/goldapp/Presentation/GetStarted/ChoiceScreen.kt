package com.example.goldapp.Presentation.GetStarted


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.CurrencyRupee
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.User.UserLogin.Screen.ShopLoginScreen
import com.example.goldapp.Presentation.User.UserLogin.Screen.UserLoginScreen

@Composable
fun ChoiceScreen(modifier: Modifier , navController: NavController) {
    var tab by remember { mutableIntStateOf(0) }
    val tabitems = listOf(
        Screen("  User    ", Icons.Filled.Person, Icons.Outlined.Person),
        Screen("Shop", Icons.Filled.CurrencyRupee, Icons.Outlined.CurrencyRupee)
    )
    Scaffold() { innerPadding ->
        TabRow(
            selectedTabIndex = tab,
            modifier = Modifier
                .padding(innerPadding)
                .background(Color(0xFFD9C10B)), indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier
                        .tabIndicatorOffset(tabPositions[tab]),
                    color = Color(0xFFD4AF37) // 🔥 GOLD LINE
                )}
        ) {
            tabitems.forEachIndexed { index, item ->
                Tab(
                    selected = index == tab,
                    onClick = {
                        tab = index
                    },
                    selectedContentColor = Color(0xFFD4AF37),   // gold
                    unselectedContentColor = Color.Gray,
                    icon = {
                        Icon(
                            if (index == tab) {
                                item.selectedicon
                            } else {
                                item.unselectedcicon
                            }, contentDescription = null
                        )
                    },
                    text = { Text(item.title) }

                )

            }
        }
        when (tab) {
            0 -> UserLoginScreen( navController)
            1 -> ShopLoginScreen(navController)
        }


    }
}

data class Screen(
    val title: String,
    val selectedicon: ImageVector,
    val unselectedcicon: ImageVector
)