package com.example.goldapp.Presentation.Shops.Add.Screen


import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.Shops.Add.ViewModel.AddproductsViewModel
import org.koin.androidx.compose.koinViewModel

data class CategoryItem(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun AddJewelleryScreen(


    viewModel: AddproductsViewModel = koinViewModel(),
    navController: NavController

) {

    val context = LocalContext.current

    val state by viewModel.state.collectAsState()

    val goldColor = Color(0xFFD4AF37)
    val darkCard = Color(0xFF111111)
    val borderColor = Color(0xFF2B2200)

    // TEXTFIELD STATES
    var productName by remember {
        mutableStateOf("")
    }

    var carat by remember {
        mutableStateOf("")
    }

    var weight by remember {
        mutableStateOf("")
    }

    var price by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    // CATEGORY
    var selectedCategory by remember {
        mutableStateOf("Necklace")
    }

    // METAL
    var selectedMetal by remember {
        mutableStateOf("Gold")
    }

    // IMAGE URI
    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    // IMAGE PICKER
    val launcher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.GetContent()

        ) {

            imageUri = it
        }

    val categories = listOf(

        CategoryItem(
            "Necklace",
            Icons.Outlined.WorkspacePremium
        ),

        CategoryItem(
            "Ring",
            Icons.Outlined.Circle
        ),

        CategoryItem(
            "Bangle",
            Icons.Outlined.RadioButtonUnchecked
        ),

        CategoryItem(
            "Earring",
            Icons.Outlined.StarBorder
        ),

        CategoryItem(
            "Pendant",
            Icons.Outlined.FavoriteBorder
        ),

        CategoryItem(
            "Other",
            Icons.Outlined.MoreHoriz
        )
    )

    // SUCCESS
    LaunchedEffect(state.success) {

        if (state.success) {

            Toast
                .makeText(
                    context,
                    "Product Added",
                    Toast.LENGTH_SHORT
                )
                .show()
            navController.navigate(Routes.ShopHome)
        }
    }
    LaunchedEffect(state.error) {

        if (state.error.isNotEmpty()) {

            Toast
                .makeText(
                    context,
                    state.error,
                    Toast.LENGTH_LONG
                )
                .show()
        }
    }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF4F4F4)
    ) {

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(
                    rememberScrollState()
                )
        ) {

            Text(

                text =
                    "Add a new jewellery item to your shop",

                fontSize = 14.sp,

                color = Color.Gray
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            // IMAGE CARD
            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(
                        RoundedCornerShape(18.dp)
                    )
                    .background(Color.Black)
                    .border(

                        width = 1.dp,

                        color = goldColor,

                        shape =
                            RoundedCornerShape(18.dp)
                    )
                    .clickable {

                        launcher.launch("image/*")
                    },

                contentAlignment = Alignment.Center
            ) {

                Column(

                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    // IMAGE CARD
                    Box(

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color.Black)
                            .border(
                                width = 1.dp,
                                color = goldColor,
                                shape = RoundedCornerShape(18.dp)
                            )
                            .clickable {

                                launcher.launch("image/*")
                            },

                        contentAlignment = Alignment.Center
                    ) {

                        if (imageUri != null) {

                            AsyncImage(

                                model = imageUri,

                                contentDescription = null,

                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(18.dp))
                            )

                        } else {

                            Column(

                                horizontalAlignment =
                                    Alignment.CenterHorizontally
                            ) {

                                Box(

                                    modifier = Modifier
                                        .size(52.dp)
                                        .clip(
                                            RoundedCornerShape(100.dp)
                                        )
                                        .background(goldColor),

                                    contentAlignment =
                                        Alignment.Center
                                ) {

                                    Icon(

                                        imageVector =
                                            Icons.Outlined.CameraAlt,

                                        contentDescription = null,

                                        tint = Color.Black
                                    )
                                }

                                Spacer(
                                    modifier = Modifier.height(12.dp)
                                )

                                Text(

                                    text = "Tap to upload photo",

                                    color = goldColor,

                                    fontWeight =
                                        FontWeight.SemiBold
                                )

                                Text(

                                    text = "PNG, JPG supported",

                                    color = Color.Gray,

                                    fontSize = 12.sp
                                )
                            }
                        }
                    }}}

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // PRODUCT NAME
            FormCard(

                title = "PRODUCT NAME",

                goldColor = goldColor,

                borderColor = borderColor
            ) {

                OutlinedTextField(

                    value = productName,

                    onValueChange = {

                        productName = it
                    },

                    placeholder = {

                        Text(
                            "e.g. Bridal Gold Necklace"
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    colors = textFieldColors()
                )
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // CATEGORY
            FormCard(

                title = "CATEGORY",

                goldColor = goldColor,

                borderColor = borderColor
            ) {

                LazyVerticalGrid(

                    columns = GridCells.Fixed(2),

                    modifier = Modifier.height(210.dp),

                    horizontalArrangement =
                        Arrangement.spacedBy(10.dp),

                    verticalArrangement =
                        Arrangement.spacedBy(10.dp)
                ) {

                    items(categories) { item ->

                        val selected =
                            selectedCategory == item.title

                        Column(

                            modifier = Modifier
                                .clip(
                                    RoundedCornerShape(12.dp)
                                )
                                .background(

                                    if (selected)
                                        goldColor
                                    else
                                        darkCard
                                )
                                .clickable {

                                    selectedCategory =
                                        item.title
                                }
                                .padding(vertical = 16.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally
                        ) {

                            Icon(

                                imageVector = item.icon,

                                contentDescription = null,

                                tint =
                                    if (selected)
                                        Color.Black
                                    else
                                        Color.LightGray
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(8.dp)
                            )

                            Text(

                                text = item.title,

                                color =
                                    if (selected)
                                        Color.Black
                                    else
                                        Color.LightGray,

                                fontWeight =
                                    FontWeight.Medium
                            )
                        }
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // METAL TYPE
            FormCard(

                title = "METAL TYPE",

                goldColor = goldColor,

                borderColor = borderColor
            ) {

                Row(

                    modifier =
                        Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    MetalButton(

                        modifier =
                            Modifier.weight(1f),

                        text = "Gold",

                        selected =
                            selectedMetal == "Gold",

                        onClick = {

                            selectedMetal = "Gold"
                        }
                    )

                    MetalButton(

                        modifier =
                            Modifier.weight(1f),

                        text = "Silver",

                        selected =
                            selectedMetal == "Silver",

                        onClick = {

                            selectedMetal = "Silver"
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // CARAT + WEIGHT
            Row(

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                Box(
                    modifier = Modifier.weight(1f)
                ) {

                    FormCard(

                        title = "CARAT (K)",

                        goldColor = goldColor,

                        borderColor = borderColor
                    ) {

                        OutlinedTextField(

                            value = carat,

                            onValueChange = {

                                carat = it
                            },

                            placeholder = {

                                Text("e.g. 22")
                            },

                            modifier =
                                Modifier.fillMaxWidth(),

                            colors = textFieldColors()
                        )
                    }
                }

                Box(
                    modifier = Modifier.weight(1f)
                ) {

                    FormCard(

                        title = "WEIGHT (G)",

                        goldColor = goldColor,

                        borderColor = borderColor
                    ) {

                        OutlinedTextField(

                            value = weight,

                            onValueChange = {

                                weight = it
                            },

                            placeholder = {

                                Text("e.g. 10.5")
                            },

                            modifier =
                                Modifier.fillMaxWidth(),

                            colors = textFieldColors()
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )



            // DESCRIPTION
            FormCard(

                title = "DESCRIPTION",

                goldColor = goldColor,

                borderColor = borderColor
            ) {

                OutlinedTextField(

                    value = description,

                    onValueChange = {

                        description = it
                    },

                    placeholder = {

                        Text("Enter description")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    colors = textFieldColors()
                )
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Button(

                onClick = {

                    val product = ProductInfo(


                        product_name = productName,

                        category = selectedCategory,

                        metal_type = selectedMetal,

                        carat =
                            carat.toIntOrNull() ?: 0,

                        weight =
                            weight.toDoubleOrNull() ?: 0.0,


                        image_url =
                            imageUri?.toString()
                    )

                    viewModel.addProduct(

                        context = context,

                        productInfo = product
                    )
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),

                colors =
                    ButtonDefaults.buttonColors(

                        containerColor =
                            Color(0xFFD4AF37),

                        contentColor =
                            Color(0xFF0B0B0B)
                    )
            ) {

                if (state.isLoading) {

                    CircularProgressIndicator(
                        color = Color.Black
                    )

                } else {

                    Text(
                        text = "Add Jewellery"
                    )
                }
            }

            // ERROR
            if (state.error.isNotEmpty()) {

                Text(

                    text = state.error,

                    color = Color.Red
                )
            }
        }
    }
}

@Composable
fun FormCard(
    title: String,
    goldColor: Color,
    borderColor: Color,
    content: @Composable ColumnScope.() -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFF0B0B0B))
            .border(
                1.dp,
                borderColor,
                RoundedCornerShape(18.dp)
            )
            .padding(10.dp)
    ) {

        Text(
            text = title,
            color = goldColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        content()
    }
}

@Composable
fun MetalButton(
    modifier: Modifier = Modifier,
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(
                if (selected) Color(0xFFD4AF37)
                else Color(0xFF1A1A1A)
            )
            .clickable {
                onClick()
            }
            .padding(vertical = 14.dp),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = text,
            color = if (selected) Color.Black else Color.LightGray,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun textFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = Color.Transparent,
    unfocusedContainerColor = Color.Transparent,
    disabledContainerColor = Color.Transparent,

    focusedBorderColor = Color.Transparent,
    unfocusedBorderColor = Color.Transparent,

    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,

    cursorColor = Color(0xFFD4AF37),

    focusedPlaceholderColor = Color.Gray,
    unfocusedPlaceholderColor = Color.Gray
)