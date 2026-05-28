package com.example.goldapp.Presentation.Shops.ShopSignUp.Screen

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Shop
import androidx.compose.material.icons.rounded.AddAPhoto
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.goldapp.Domain.Model.ShopFormData
import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.Shops.ShopSignUp.ViewModel.ShopSignUpViewModel
import com.example.goldapp.Presentation.User.UserLogin.Screen.CustomButton
import com.example.goldapp.Presentation.User.UserLogin.Screen.CustomDivider
import com.example.goldapp.Presentation.User.UserSignUp.Screen.CustomText
import com.example.goldapp.Presentation.User.UserSignUp.Screen.CustomTextField
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ShopInformationScreen(
    navController: NavController,
    viewModel: ShopSignUpViewModel = koinViewModel()
) {
     val state =  viewModel.shopSignUpState.collectAsStateWithLifecycle()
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
            navController.navigate(Routes.ShopHome)
        }
    }

    LaunchedEffect(key1 = state.value.error) {
        state.value.error?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
        }
    }

    val data = navController
        .previousBackStackEntry
        ?.savedStateHandle
        ?.get<ShopFormData>("form")

    var imageUri by remember { mutableStateOf<Uri?>(null) }

    var shopname by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    // 🔹 Image Picker
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        imageUri = uri
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        CustomText(
            "Shop Information",
            modifier = Modifier
        )

        CustomDivider()
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            colors = CardDefaults.cardColors(Color(0xFFB7A408))
        ) {

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                if (imageUri == null) {

                    // 📸 Show Icon when no image selected
                    Icon(
                        imageVector = Icons.Rounded.CameraAlt,
                        contentDescription = null,
                        modifier = Modifier
                            .size(80.dp)
                            .padding(10.dp)
                            .clickable {
                                launcher.launch("image/*") // open gallery
                            }
                    )

                    Text("Tap to add image", fontSize = 25.sp)
                    Text("JPG, PNG up to 5MB", fontSize = 16.sp, modifier = Modifier.padding(10.dp))

                } else {

                    // 🖼 Show selected image
                    Image(
                        painter = rememberAsyncImagePainter(imageUri),
                        contentDescription = null,
                        modifier = Modifier
                            .size(200.dp)
                            .clickable {
                                launcher.launch("image/*") // change image
                            }
                    )
                }
            }
        }
        CustomDivider()

        CustomTextField(
            shopname,
            modifier = Modifier,
            { text -> shopname = text },
            leadingIcon = Icons.Default.Shop,
            hint = "SHOP NAME ",
            maxLines = 1,
            Label = " Enter your shop name",
            keyboardType = KeyboardType.Text
        )

        CustomTextField(
            address,
            modifier = Modifier,
            { text -> address = text },
            leadingIcon = Icons.Default.LocationOn,
            hint = "ADDRESS ",
            maxLines = 1,
            Label = " Enter your address",
            keyboardType = KeyboardType.Text
        )
        Spacer(modifier = Modifier.height(30.dp))

        CustomButton("SUBMIT") {
            val uri = imageUri ?: run {
                Toast.makeText(context, "Select image", Toast.LENGTH_SHORT).show()
                return@CustomButton
            }

            val d = data ?: run {
                Toast.makeText(context, "Data missing", Toast.LENGTH_SHORT).show()
                return@CustomButton
            }

            val shopdata = ShopInfo(
                shopname = shopname,
                ownername = d.ownername,
                email = d.email,
                password = d.password,
                address = address,
                phone = d.phone,
                shopimage = uri
            )

            viewModel.shopsignup(shopdata, context)
        }

    }

}