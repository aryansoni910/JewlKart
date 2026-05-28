package com.example.goldapp.Presentation.Shops.ShopProfile.Screen

import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.Shops.ShopProfile.ViewModel.ShopProfileViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalMaterial3ExpressiveApi::class
)
@Composable
fun ShopProfileScreen(
    viewModel: ShopProfileViewModel = koinViewModel(),
    navController: NavController
) {
    val state by viewModel.shopState.collectAsStateWithLifecycle()
    val updateState by viewModel.updateShopState.collectAsStateWithLifecycle()

    var isEditing by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    val context = LocalContext.current

    var shopName by remember { mutableStateOf("") }
    var ownerName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var image by remember { mutableStateOf(Uri.EMPTY) }

    // ✅ Fetch data on launch
    LaunchedEffect(Unit) {
        viewModel.getShopData()
    }

    // ✅ Fill fields whenever state.success object changes
    LaunchedEffect(state.success) {
        state.success?.let {
            shopName = it.shopname
            ownerName = it.ownername
            email = it.email
            phone = it.phone
            address = it.address
            image = Uri.parse(it.shopimage)
        }
    }

    // ✅ Handle update success — reset state after handling
    LaunchedEffect(updateState.success) {
        updateState.success?.let {
            Toast.makeText(context, "Profile Updated", Toast.LENGTH_SHORT).show()
            isEditing = false
            viewModel.getShopData()
            viewModel.resetUpdateState() // ✅ Clear so toast doesn't repeat
        }
    }

    // ✅ Handle update error — reset state after handling
    LaunchedEffect(updateState.error) {
        updateState.error?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            viewModel.resetUpdateState() // ✅ Clear so toast doesn't repeat
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    androidx.compose.foundation.layout.Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Store, null)
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = "Shop Profile",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            )
        }
    ) { padding ->

        when {
            state.loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.success != null -> {
                val shop = state.success!!

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .verticalScroll(rememberScrollState())
                ) {
                    ShopHeaderSection(
                        shopName = shopName,
                        email = email,
                        image = image.toString()
                    )

                    ShopDetailsSection(
                        isEditing = isEditing,
                        shopName = shopName,
                        ownerName = ownerName,
                        email = email,
                        phone = phone,
                        address = address,
                        onShopNameChange = { shopName = it },
                        onOwnerNameChange = { ownerName = it },
                        onPhoneChange = { phone = it },
                        onAddressChange = { address = it }
                    )

                    if (updateState.loading) {
                        LinearProgressIndicator(
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    ShopActionSection(
                        isEditing = isEditing,
                        onEditClick = {
                            if (isEditing) {
                                viewModel.updateShop(
                                    ShopInfo(
                                        shopname = shopName,
                                        ownername = ownerName,
                                        email = email,
                                        phone = phone,
                                        address = address,
                                        shopimage = image,
                                        password = shop.password
                                    )
                                )
                            } else {
                                isEditing = true
                            }
                        },
                        onLogoutClick = {
                            showLogoutDialog = true
                        }
                    )
                }
            }

            state.error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(state.error!!)
                }
            }
        }
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.shopLogout()
                        navController.navigate(Routes.GetStarted) {
                            popUpTo(Routes.GetStarted) {
                                inclusive = true
                            }
                        }
                    }
                ) {
                    Text("Logout")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Cancel")
                }
            },
            title = { Text("Confirm Logout") },
            text = { Text("Are you sure you want to logout?") }
        )
    }
}

@Composable
fun ShopHeaderSection(
    shopName: String,
    email: String,
    image: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(Color.Black)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = image,
                contentDescription = null,
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = shopName, color = Color(0xFFE0B433))
            Text(text = email, color = Color(0xFFE0B433))
        }
    }
}

@Composable
fun ShopDetailsSection(
    isEditing: Boolean,
    shopName: String,
    ownerName: String,
    email: String,
    phone: String,
    address: String,
    onShopNameChange: (String) -> Unit,
    onOwnerNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onAddressChange: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            ShopField(
                label = "Shop Name",
                value = shopName,
                icon = Icons.Default.Store,
                isEditing = isEditing,
                onChange = onShopNameChange
            )
            ShopField(
                label = "Owner Name",
                value = ownerName,
                icon = Icons.Default.Person,
                isEditing = isEditing,
                onChange = onOwnerNameChange
            )
            ShopField(
                label = "Email",
                value = email,
                icon = Icons.Default.Email,
                isEditing = false, // Email always read-only
                onChange = {}
            )
            ShopField(
                label = "Phone",
                value = phone,
                icon = Icons.Default.Phone,
                isEditing = isEditing,
                onChange = onPhoneChange
            )
            ShopField(
                label = "Address",
                value = address,
                icon = Icons.Default.LocationOn,
                isEditing = isEditing,
                onChange = onAddressChange
            )
        }
    }
}

@Composable
fun ShopField(
    label: String,
    value: String,
    icon: ImageVector,
    isEditing: Boolean,
    onChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        leadingIcon = { Icon(icon, null) },
        readOnly = !isEditing,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    )
}

@Composable
fun ShopActionSection(
    isEditing: Boolean,
    onEditClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Button(
            onClick = onEditClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(Color.Black)
        ) {
            Text(
                text = if (isEditing) "Save Changes" else "Edit Profile",
                color = Color(0xFFD7C009)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedButton(
            onClick = onLogoutClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}