package com.example.goldapp.Presentation.User.UserLogin.Screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.User.UserLogin.ViewModel.LoginViewModel
import com.example.goldapp.R
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun UserLoginScreen(navController: NavController, viewModel: LoginViewModel = koinViewModel()) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPassword by remember { mutableStateOf(true) }

    val state = viewModel.signinState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    if (state.value.loading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            LoadingIndicator()
        }
    }
    LaunchedEffect(key1 = state.value.success) {
        state.value.success?.let {
            Toast.makeText(context, "Successfully Logged in", Toast.LENGTH_SHORT).show()
            navController.navigate(Routes.UserHome)
        }
    }

    LaunchedEffect(key1 = state.value.error) {
        state.value.error?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(painterResource(R.drawable.jewellwerylogo), contentDescription = null)
            CustomDivider()

            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "SIGN IN ",
                    modifier = Modifier.padding(start = 22.dp),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily.Monospace
                )
            }
            CustomFiled(
                Text = email,
                onValueChange = { email = it },
                leadingIcon = Icons.Filled.Email,
                hint = "Enter your email",
                keyboardType = KeyboardType.Email,
                maxLines = 1,
                label = "Email"

            )

            // ✅ PASSWORD FIELD
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                placeholder = { Text("Enter your password") },

                leadingIcon = {
                    Icon(
                        imageVector = if (isPassword)
                            Icons.Default.Visibility
                        else
                            Icons.Default.VisibilityOff,
                        contentDescription = "Toggle Password",
                        modifier = Modifier.clickable {
                            isPassword = !isPassword   // 🔥 toggle
                        }
                    )
                },

                visualTransformation = if (isPassword)
                    PasswordVisualTransformation()
                else
                    VisualTransformation.None,

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),

                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(10.dp)
            )
            Spacer(modifier = Modifier.height(20.dp))

            CustomButton("SIGN IN") {
                if (email.isNotEmpty() && password.isNotEmpty()) {

                    val userinfo = Userinfo(
                        email = email,
                        password = password,
                        name = "",
                        address = "",
                        phone = "",
                    )
                    viewModel.signIn(userinfo)  // ✅ API call
                } else {
                    Toast.makeText(context, "Enter all fields", Toast.LENGTH_SHORT).show()
                }

            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Don't have an account? ",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily.Monospace
                )

                TextButton(
                    onClick = {
                        navController.navigate(Routes.UserSIgnUp)
                    },
                    contentPadding = PaddingValues(0.dp) // removes extra spacing
                ) {
                    Text(text = "Sign Up", color = Color.Black)
                }
            }


        }


    }


}

@Composable
fun Image(painterResource: Painter) {
    Image(
        painter = painterResource(R.drawable.jewellwerylogo),
        contentDescription = null,
        modifier = Modifier.size(260.dp)
    )
}

@Composable
fun CustomFiled(
    Text: String,
    onValueChange: (String) -> Unit,
    leadingIcon: ImageVector,
    hint: String,
    label: String ,
    maxLines: Int,
    keyboardType: KeyboardType

) {
    OutlinedTextField(
        value = Text,
        onValueChange = { onValueChange(it) }, // ✅ allow all input
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),
        leadingIcon = {
            Icon(leadingIcon, contentDescription = null)
        },
        label = {Text(label)},
        placeholder = { Text(hint) },
        singleLine = true
    )
}

@Composable
fun CustomButton(text: String, onclick: () -> Unit) {
    Button(
        onClick = { onclick() },
        colors = ButtonDefaults.buttonColors(Color.Black),
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 50.dp, end = 50.dp)
    ) {
        Text(text, color = Color(0xFFB7A408), fontSize = 20.sp)
    }
}


@Composable
fun CustomDivider() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Divider(
            color = Color(0xFFD9C10B),
            thickness = 1.dp,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = "◆",   // diamond shape
            fontSize = 28.sp,
            color = Color(0xFFD4AF37), modifier = Modifier.padding(10.dp)
        )   // Orange diamond

        Divider(
            color = Color(0xFFD9C10B),
            thickness = 1.dp,
            modifier = Modifier.weight(1f)
        )
    }
}