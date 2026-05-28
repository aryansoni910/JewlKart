package com.example.goldapp.Presentation.Shops.Home.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person4
import androidx.compose.material.icons.filled.PersonPin
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AttachMoney
import androidx.compose.material.icons.outlined.DesignServices
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonPin
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.goldapp.Presentation.Calculator.Screen.CalculatorScreen
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.Shops.Add.Screen.AddJewelleryScreen
import com.example.goldapp.Presentation.Shops.GetAllCustomDesign.Screen.AdminCustomDesignScreen
import com.example.goldapp.Presentation.Shops.GetAllSell.Screen.AdminSellRequestsScreen
import com.example.goldapp.Presentation.Shops.ProductsOrder.Screen.ProductsOrderScreen
import com.example.goldapp.Presentation.Shops.ShopProfile.Screen.ShopProfileScreen
import com.example.goldapp.Presentation.User.AllShopUser.Screen.GetAllShopUserScreen
import com.example.goldapp.Presentation.User.CustomDesign.Screen.CustomDesignScreen
import com.example.goldapp.Presentation.User.Rates.Screen.MetalRatesScreen
import com.example.goldapp.Presentation.User.UserHome.Screen.CartScreen
import com.example.goldapp.Presentation.User.UserHome.Screen.NavigationItem
import com.example.goldapp.Presentation.User.UserProfile.Screen.UserProfileScreen
import com.example.goldapp.R
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopHomeScreen(navController: NavController) {
    val items = listOf(
        NavigationItem("Orders", Icons.Filled.ShoppingCart, Icons.Outlined.Home),
        NavigationItem("Sell", Icons.Filled.Sell, Icons.Outlined.DesignServices),
        NavigationItem("Design", Icons.Filled.DesignServices, Icons.Outlined.AttachMoney),
        NavigationItem("Add", Icons.Filled.Add, Icons.Outlined.Add
        ),
        NavigationItem("Profile", Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle)
    )
    var selectedItem by rememberSaveable { mutableStateOf(0) }

    Scaffold(

        // 🔥 TOP BAR
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "JEWEL KART",
                            color = Color(0xFFE7B009)
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Image(
                            painter = painterResource(R.drawable.jewellwerylogo),
                            contentDescription = null,
                            modifier = Modifier.size(40.dp),
                            colorFilter = ColorFilter.tint(Color(0xFFE7B009))
                        )
                    }
                }, actions =
                    {IconButton(onClick = { navController.navigate(Routes.Calculator)}){
                        Icon(
                            imageVector = Icons.Default.Calculate,
                            contentDescription = null, Modifier.size(30.dp)
                            , tint = Color(0xFFE7B009)                        )
                    } },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                )
            )
        },

        // 🔥 BOTTOM BAR
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(WindowInsets.systemBars.asPaddingValues())
            ) {
                NavigationBar(
                    containerColor = Color.Black
                ) {
                    items.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = selectedItem == index,
                            onClick = { selectedItem = index },

                            icon = {
                                Icon(
                                    imageVector = if (index == selectedItem)
                                        item.selectedIcon
                                    else
                                        item.unselectedIcon,
                                    contentDescription = null
                                )
                            },

                            label = {
                                Text(text = item.title)
                            },

                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color(
                                    0xFFE7B009
                                ),
                                selectedTextColor = Color(0xFFE7B009),
                                unselectedIconColor = Color.Gray,
                                unselectedTextColor = Color.Gray,
                                indicatorColor = Color.Transparent
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (selectedItem) {
                0 -> ProductsOrderScreen(navController)
                1 -> AdminSellRequestsScreen(navController)
                2 -> AdminCustomDesignScreen(navController)
                3 -> AddJewelleryScreen(navController = navController)
                4 -> ShopProfileScreen(navController = navController)
            }
        }
    }


}