package com.example.goldapp.Presentation.User.UserHome.Screen

import android.R.attr.data
import android.content.Intent
import android.net.Uri
import android.net.Uri.fromParts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import android.provider.Settings
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.example.goldapp.Presentation.Calculator.Screen.CalculatorScreen
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.User.AllShopUser.Screen.GetAllShopUserScreen
import com.example.goldapp.Presentation.User.CustomDesign.Screen.CustomDesignScreen
import com.example.goldapp.Presentation.User.GetAllProducts.Screen.AllProductsScreen
import com.example.goldapp.Presentation.User.Rates.Screen.MetalRatesScreen
import com.example.goldapp.Presentation.User.UserProfile.Screen.UserProfileScreen
import com.example.goldapp.Presentation.User.UserProfile.ViewModel.GetUserDataViewModel
import com.example.goldapp.R
import io.ktor.client.plugins.sse.SSEBufferPolicy
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserHome(navController: NavController, viewModel: GetUserDataViewModel = koinViewModel()) {
    val context = LocalContext.current

    val state by viewModel.userdataState.collectAsState()
    val items = listOf(
        NavigationItem("Home", Icons.Filled.Home, Icons.Outlined.Home),
        NavigationItem("Design", Icons.Filled.DesignServices, Icons.Outlined.DesignServices),
        NavigationItem("Rates", Icons.Filled.AttachMoney, Icons.Outlined.AttachMoney),
        NavigationItem(
            "Buy", Icons.Filled.Collections, Icons.Outlined.Collections
        ),
        NavigationItem("Profile", Icons.Filled.PersonPin, Icons.Outlined.PersonPin)

    )


    val draweritem = listOf(
        DrawerItem("Home", Icons.Filled.Home, Routes.UserHome),
        DrawerItem("Sell", Icons.Filled.Sell, Routes.SellGold),
        DrawerItem("Calculator", Icons.Filled.Calculate, Routes.Calculator),
        DrawerItem("Order Custom Design", Icons.Filled.DesignServices, Routes.getCustomDesign),
        DrawerItem("Track Sell", Icons.Filled.LocationOn, Routes.tracksell),
        DrawerItem("Products Order", Icons.Filled.ShoppingCart, Routes.GetProductById),
        DrawerItem("Settings", Icons.Filled.Settings, Routes.UserHome),
        DrawerItem("About Us", Icons.Filled.Info, Routes.AboutUs)
    )
    val drawerstate = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var selectedItem by rememberSaveable { mutableStateOf(0) }
    var draweritemindex by rememberSaveable { mutableStateOf(0) }
    var email by rememberSaveable { mutableStateOf("") }
    var name by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(state.success) {
        state.success?.let {
            name = it.name ?: ""
            email = it.email ?: ""

        }
    }
    LaunchedEffect(Unit) {
        viewModel.getuserdata()
    }

    ModalNavigationDrawer(
        drawerState = drawerstate,
        modifier = Modifier.fillMaxHeight(),
        drawerContent = {
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.75f)
                    .fillMaxHeight()
                    .background(Color.Black)
            ) {


                Spacer(modifier = Modifier.height(20.dp))

                DrawerHeader(name = name, email = email)
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFF232002),
                    thickness = 1.dp
                )
                Spacer(modifier = Modifier.height(20.dp))
                Column(
                    modifier = Modifier
                        .background(Color.Black)
                        .verticalScroll(rememberScrollState())
                ) {
                    draweritem.forEachIndexed { index, item ->

                        if (index == 6) {
                            HorizontalDivider(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 10.dp, bottom = 10.dp),
                                color = Color(0xFF232002),
                                thickness = 1.dp
                            )
                        }
                        NavigationDrawerItem(
                            modifier = Modifier.fillMaxWidth(),

                            label = {
                                Text(
                                    text = item.title,
                                    color = if (index == draweritemindex) Color(0xFFE7B009) else Color.Gray,

                                    )

                            },
                            onClick = {
                                draweritemindex = index

                                if (item.title == "Settings") {
                                    val intent =
                                        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                                            data = fromParts("package", context.packageName, null)
                                        }
                                    context.startActivity(intent)
                                    draweritemindex = 0
                                } else {
                                    navController.navigate(item.routes)
                                }

                                scope.launch { drawerstate.close() }
                            },
                            selected = index == draweritemindex,
                            icon = {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = null,
                                    tint = if (index == draweritemindex) Color(0xFFE7B009) else Color.Gray,
                                )
                            }, colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = Color(0xFFFCBF06).copy(alpha = 0.3f),
                            )


                        )


                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 16.dp),
                    verticalArrangement = Arrangement.Bottom
                ) {


                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth(),
                        color = Color(0xFF232002),
                        thickness = 1.dp
                    )
                    NavigationDrawerItem(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        label = {
                            Text(
                                "Logout",
                                color = if (7 == draweritemindex) Color(0xFFE7B009) else Color.Red
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Filled.Logout,
                                contentDescription = null,
                                tint = if (7 == draweritemindex) Color(0xFFE7B009) else Color.Red
                            )
                        },
                        onClick = {
                            draweritemindex = 7
                            viewModel.logout()
                            navController.navigate(Routes.GetStarted) {
                                popUpTo(Routes.GetStarted) { inclusive = true }
                            }
                            scope.launch { drawerstate.close() }
                        },
                        selected = draweritemindex == 7,
                        colors = NavigationDrawerItemDefaults.colors(
                            selectedContainerColor = Color(0xFFFCBF06).copy(alpha = 0.3f),
                        )
                    )


                }
                draweritemindex = 0

            }
        }, scrimColor = Color.Black.copy(alpha = 0.5f)
    ) {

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
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerstate.open() } }) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = null,
                                tint = Color(0xFFE7B009)
                            )
                        }
                    },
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

            // 🔥 CONTENT AREA (FULL SCREEN FIX)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                when (selectedItem) {
                    0 -> GetAllShopUserScreen()
                    1 -> CustomDesignScreen(navController = navController)
                    2 -> MetalRatesScreen()
                    3 -> AllProductsScreen()
                    4 -> UserProfileScreen(navController = navController)
                }
            }
        }


    }

}
// 🔥 SCREENS (PLACEHOLDERS)

@Composable
fun HomeScreen() {
    Text("Home Screen")
}


@Composable
fun CartScreen() {
    Text("Cart Screen")
}


// 🔥 MODEL
data class NavigationItem(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

data class DrawerItem(
    val title: String,
    val icon: ImageVector,
    val routes: Routes,
    val action: (() -> Unit)? = null
)

@Composable
fun DrawerHeader(name: String, email: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.Black
            )


            .padding(start = 20.dp, end = 20.dp, top = 48.dp, bottom = 22.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Avatar circle
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFF735804), Color(0xFFEEBC23))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = name.take(1).uppercase(),
                    color = Color.Black,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            // Name & Email
            Column {
                Text(
                    text = name,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = email,
                    color = Color(0xFF937106),
                    fontSize = 15.sp
                )
            }
        }
    }
}