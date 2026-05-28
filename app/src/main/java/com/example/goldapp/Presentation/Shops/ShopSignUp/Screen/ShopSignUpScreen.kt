package com.example.goldapp.Presentation.Shops.ShopSignUp.Screen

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
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldapp.Domain.Model.ShopFormData
import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.User.UserSignUp.Screen.CustomText
import com.example.goldapp.Presentation.User.UserSignUp.Screen.CustomTextField
import com.example.goldapp.Presentation.User.UserLogin.Screen.CustomButton
import com.example.goldapp.Presentation.User.UserLogin.Screen.CustomDivider
import com.example.goldapp.R
import org.koin.core.component.getScopeName


@Composable
fun ShopSignUpScreen(navController: NavController) {
    val context = LocalContext.current
    Scaffold() { innerpadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerpadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            Box(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerpadding),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    var ownername by remember { mutableStateOf("") }
                    var email by remember { mutableStateOf("") }
                    var phone by remember { mutableStateOf("") }
                    var password by remember { mutableStateOf("") }
                    var isPassword by remember { mutableStateOf(true) }


                    Image(
                        painter = painterResource(R.drawable.jewellwerylogo),
                        contentDescription = null,
                        modifier = Modifier.size(120.dp)
                    )
                    CustomDivider()

                    Column(modifier = Modifier.fillMaxSize()) {
                        CustomText(text = "PERSONAL INFORMATION", modifier = Modifier)
                        CustomTextField(
                            ownername,
                            modifier = Modifier,
                            { text -> ownername = text },
                            leadingIcon = Icons.Default.Person,
                            hint = "FULL NAME ",
                            maxLines = 1,
                            Label = " Enter your name",
                            keyboardType = KeyboardType.Text
                        )
                        CustomTextField(
                            email,
                            modifier = Modifier,
                            { text -> email = text },
                            leadingIcon = Icons.Default.Email,
                            hint = "EMAIL ADDRESS ",
                            maxLines = 1,
                            Label = " Enter your email",
                            keyboardType = KeyboardType.Email
                        )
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
                        CustomTextField(
                            phone.toString(),
                            modifier = Modifier,
                            { text -> phone = text },
                            leadingIcon = Icons.Default.Phone,
                            hint = "PHONE NUMBER ",
                            maxLines = 1,
                            Label = " Enter your phone no.",
                            keyboardType = KeyboardType.Phone
                        )


                        Spacer(modifier = Modifier.height(10.dp))
                        CustomButton("NEXT") {
                            if (email.isNotEmpty() && password.isNotEmpty() && ownername.isNotEmpty() && phone.isNotEmpty()){
                                val data = ShopFormData(
                                    ownername = ownername,
                                    email = email,
                                    phone = phone,
                                    password = password
                                )

                                // ✅ Pass data
                                navController.currentBackStackEntry
                                    ?.savedStateHandle

                                    ?.set("form", data)

                                navController.navigate(Routes.ShopInformation)
                            }

                                else {
                                    Toast.makeText(context, "Enter all fields", Toast.LENGTH_SHORT).show()

                            }
                        }


                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Already have an account? ",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium,
                                fontFamily = FontFamily.Monospace
                            )

                            TextButton(
                                onClick = {
                                    navController.navigate(Routes.ShopLogin)
                                },
                                contentPadding = PaddingValues(0.dp) // removes extra spacing
                            ) {
                                Text(text = "Sign In", color = Color.Black)
                            }
                        }
                    }

                }

            }


        }
    }
}