package com.example.goldapp.Presentation.User.UserProfile.Screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.User.UserProfile.ViewModel.GetUserDataViewModel
import org.koin.androidx.compose.koinViewModel


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun UserProfileScreen(
    viewModel: GetUserDataViewModel = koinViewModel(), navController: NavController
) {
    val state by viewModel.userdataState.collectAsStateWithLifecycle()
    val updateState by viewModel.updateuserstate.collectAsStateWithLifecycle()

    var isEditing by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    val context = LocalContext.current

    // 🔥 Local editable states
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    // 🔥 Fetch data
    LaunchedEffect(Unit) {
        viewModel.getuserdata()
    }

    // 🔥 Fill UI when data comes
    LaunchedEffect(state.success) {
        state.success?.let {
            name = it.name ?: ""
            email = it.email ?: ""
            phone = it.phone ?: ""
            address = it.address ?: ""
        }
    }

    // 🔥 Update success
    LaunchedEffect(updateState.success) {
        updateState.success?.let {
            Toast.makeText(context, "Profile Updated", Toast.LENGTH_SHORT).show()
            viewModel.getuserdata()
            isEditing = false
        }
    }

    // 🔥 Update error
    LaunchedEffect(updateState.error) {
        updateState.error?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Your Profile", fontWeight = FontWeight.Bold)
                    }
                }
            )
        }
    ) { padding ->

        when {
            state.loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    LoadingIndicator()
                }
            }

            state.success != null -> {

                val user = state.success!!

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .verticalScroll(rememberScrollState())
                ) {

                    ProfileHeaderSection(name, email)

                    ProfileDetailsSection(
                        isEditing = isEditing,
                        name = name,
                        email = email,
                        phone = phone,
                        address = address,
                        onNameChange = { name = it },
                        onPhoneChange = { phone = it },
                        onAddressChange = { address = it }
                    )

                    if (updateState.loading) {
                        LinearProgressIndicator(Modifier.fillMaxWidth())
                    }

                    ActionsSection(
                        isEditing = isEditing,
                        onEditToggle = {
                            if (isEditing) {
                                // 🔥 SAVE DATA
                                viewModel.updateuser(
                                    Userinfo(
                                        name = name,
                                        email = email,
                                        phone = phone,
                                        address = address,
                                        password = user.password
                                    )
                                )
                            } else {
                                isEditing = true
                            }
                        },
                        onLogoutClick = { showLogoutDialog = true }
                    )
                }
            }

            state.error != null -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Error: ${state.error}")
                }
            }
        }
    }

    // 🔥 Logout Dialog
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            confirmButton = {
                Button(onClick = {
                    viewModel.logout()
                    navController.navigate(Routes.GetStarted) {
                        popUpTo(Routes.GetStarted) { inclusive = true }
                    }
                }) {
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
fun ProfileHeaderSection(name: String, email: String) {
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

            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(Color(0xFFB48B0A), Color(0xFFE0B433))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = name.take(2).uppercase(),
                    color = Color.White
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(name.ifEmpty { "User Name" }, color = Color(0xFFE0B433))
            Text(email.ifEmpty { "user@email.com" }, color = Color(0xFFE0B433))
        }
    }
}

@Composable
fun ProfileDetailsSection(
    isEditing: Boolean,
    name: String,
    email: String,
    phone: String,
    address: String,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onAddressChange: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(Modifier.padding(16.dp)) {

            ProfileField("Name", name, Icons.Default.Person, isEditing, onNameChange)
            ProfileField("Email", email, Icons.Default.Email, false) {}
            ProfileField("Phone", phone, Icons.Default.Phone, isEditing, onPhoneChange)
            ProfileField("Address", address, Icons.Default.LocationOn, isEditing, onAddressChange)
        }
    }
}

@Composable
fun ProfileField(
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
fun ActionsSection(
    isEditing: Boolean,
    onEditToggle: () -> Unit,
    onLogoutClick: () -> Unit
) {
    Column(Modifier.padding(16.dp)) {

        Button(
            onClick = onEditToggle,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(Color.Black)
        ) {
            Text(
                if (isEditing) "Save Changes" else "Edit Profile",
                color = Color(0xFFD7C009)
            )
        }

        Spacer(Modifier.height(10.dp))

        OutlinedButton(
            onClick = onLogoutClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}