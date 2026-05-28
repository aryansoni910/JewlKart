package com.example.goldapp.Presentation.User.GetAllProducts.Screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Presentation.User.GetAllProducts.ViewModel.GetAllProductsViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun AllProductsScreen(

    viewModel: GetAllProductsViewModel = koinViewModel()

) {

    val state by viewModel.state.collectAsState()

    val goldColor = Color(0xFFD4AF37)

    var selectedCategory by remember {

        mutableStateOf("All")
    }

    val categories = listOf(

        "All",
        "Necklace",
        "Ring",
        "Bangle",
        "Earring"
    )

    val filteredProducts =

        if (selectedCategory == "All") {

            state.products

        } else {

            state.products.filter {

                it.category.equals(
                    selectedCategory,
                    ignoreCase = true
                )
            }
        }

    Surface(

        modifier = Modifier.fillMaxSize(),

        color = Color(0xFFF5F5F5)
    ) {

        when {

            state.isLoading -> {

                Box(

                    modifier = Modifier.fillMaxSize(),

                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator(
                        color = goldColor
                    )
                }
            }

            state.error.isNotEmpty() -> {

                Box(

                    modifier = Modifier.fillMaxSize(),

                    contentAlignment = Alignment.Center
                ) {

                    Text(

                        text = state.error,

                        color = Color.Red,

                        fontWeight = FontWeight.Bold
                    )
                }
            }

            else -> {

                Column(

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                ) {

                    Text(

                        text = "Our Collection",

                        fontSize = 24.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Text(

                        text =
                            "${filteredProducts.size} items available",

                        color = Color.Gray
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    LazyRow(

                        horizontalArrangement =
                            Arrangement.spacedBy(10.dp)
                    ) {

                        items(categories.size) { index ->

                            val category = categories[index]

                            val isSelected =
                                selectedCategory == category

                            Box(

                                modifier = Modifier
                                    .clip(
                                        RoundedCornerShape(50.dp)
                                    )
                                    .background(

                                        if (isSelected)
                                            Color.Black
                                        else
                                            Color.White
                                    )
                                    .border(
                                        1.dp,
                                        Color.LightGray,
                                        RoundedCornerShape(50.dp)
                                    )
                                    .clickable {

                                        selectedCategory =
                                            category
                                    }
                                    .padding(
                                        horizontal = 18.dp,
                                        vertical = 10.dp
                                    )
                            ) {

                                Text(

                                    text = category,

                                    color =

                                        if (isSelected)
                                            goldColor
                                        else
                                            Color.Gray
                                )
                            }
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    LazyVerticalGrid(

                        columns = GridCells.Fixed(2),

                        verticalArrangement =
                            Arrangement.spacedBy(14.dp),

                        horizontalArrangement =
                            Arrangement.spacedBy(14.dp),

                        modifier = Modifier.fillMaxSize()
                    ) {

                        items(filteredProducts) { product ->

                            ProductItem(
                                product = product
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProductItem(

    product: ProductInfo,

    viewModel: GetAllProductsViewModel = koinViewModel()

) {

    val context = LocalContext.current

    val updateState by viewModel.updateState.collectAsState()

    val goldColor = Color(0xFFD4AF37)

    var showDialog by remember {

        mutableStateOf(false)
    }

    var userName by remember {

        mutableStateOf("")
    }

    var userPhone by remember {

        mutableStateOf("")
    }

    var userAddress by remember {

        mutableStateOf("")
    }

    // SUCCESS
    LaunchedEffect(updateState.successMessage) {

        if (updateState.successMessage.isNotEmpty()) {

            Toast.makeText(
                context,
                updateState.successMessage,
                Toast.LENGTH_SHORT
            ).show()
            viewModel.clearMessages()
        }
    }

    // ERROR
    LaunchedEffect(updateState.error) {

        if (updateState.error.isNotEmpty()) {

            Toast.makeText(
                context,
                updateState.error,
                Toast.LENGTH_SHORT
            ).show()
            viewModel.clearMessages()
        }
    }

    if (showDialog) {

        AlertDialog(

            onDismissRequest = {

                if (!updateState.isLoading) {

                    showDialog = false
                }
            },

            title = {

                Text(

                    text = "Confirm Details",

                    fontWeight = FontWeight.Bold
                )
            },

            text = {

                Column {

                    OutlinedTextField(

                        value = userName,

                        onValueChange = {

                            userName = it
                        },

                        label = {

                            Text("Enter Name")
                        },

                        modifier =
                            Modifier.fillMaxWidth()
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    OutlinedTextField(

                        value = userPhone,

                        onValueChange = {

                            userPhone = it
                        },

                        label = {

                            Text("Enter Phone")
                        },

                        modifier =
                            Modifier.fillMaxWidth()
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    OutlinedTextField(

                        value = userAddress,

                        onValueChange = {

                            userAddress = it
                        },

                        label = {

                            Text("Enter Address")
                        },

                        modifier =
                            Modifier.fillMaxWidth(),

                        minLines = 3
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    // LOADING
                    if (updateState.isLoading) {

                        CircularProgressIndicator(
                            color = goldColor
                        )
                    }
                }
            },

            confirmButton = {

                Button(

                    onClick = {

                        if (
                            userName.isEmpty() ||
                            userPhone.isEmpty() ||
                            userAddress.isEmpty()
                        ) {

                            Toast.makeText(
                                context,
                                "Please fill all fields",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else {

                            val userData = ProductInfo(

                                user_name = userName,

                                user_phone = userPhone,

                                user_address = userAddress,

                                add_to_cart = true
                            )

                            viewModel.updateProducts(

                                productId =
                                    product.product_id ?: "",

                                productInfo =
                                    userData
                            )

                            showDialog = false
                        }
                    },

                    enabled = !updateState.isLoading,

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                goldColor
                        )
                ) {

                    Text(

                        text =

                            if (updateState.isLoading)
                                "Loading..."
                            else
                                "Confirm",

                        color = Color.Black
                    )
                }
            },

            dismissButton = {

                OutlinedButton(

                    onClick = {

                        showDialog = false
                    },

                    enabled = !updateState.isLoading
                ) {

                    Text(
                        text = "Reject"
                    )
                }
            }
        )
    }

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(18.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column {

            Box {

                AsyncImage(

                    model = product.image_url,

                    contentDescription = null,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                        .clip(
                            RoundedCornerShape(
                                topStart = 18.dp,
                                topEnd = 18.dp
                            )
                        ),

                    contentScale = ContentScale.Crop
                )

                Box(

                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF2B2200))
                        .padding(
                            horizontal = 10.dp,
                            vertical = 5.dp
                        )
                ) {

                    Text(

                        text =
                            "${product.metal_type} - ${product.carat}K",

                        color = goldColor,

                        fontSize = 10.sp,

                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Column(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {

                Text(

                    text =
                        product.product_name,

                    fontSize = 18.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color.Black,

                    maxLines = 1,

                    overflow = TextOverflow.Ellipsis
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(

                    text =
                        "Shop : ${product.shop_name}",

                    fontSize = 13.sp,

                    color = Color(0xFF968807),

                    maxLines = 1
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(

                    text =
                        "${product.weight}g · ${product.category}",

                    color = Color.DarkGray,

                    fontSize = 13.sp
                )



                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                Button(

                    onClick = {

                        showDialog = true
                    },

                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(48.dp),

                    shape =
                        RoundedCornerShape(12.dp),

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                goldColor
                        )
                ) {

                    Text(

                        text = "Add to cart",

                        color = Color.Black,

                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}