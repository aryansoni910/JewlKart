package com.example.goldapp.Presentation.User.ProductOrder.Screen


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Presentation.User.ProductOrder.ViewModel.GetProductByIdViewModel
import com.example.goldapp.Presentation.User.ProductOrder.ViewModel.GetProductByIdViewModelState
import org.koin.androidx.compose.koinViewModel

// COLORS

private val Gold = Color(0xFFC9A84C)
private val CardBg = Color(0xFF111111)
private val DividerCol = Color(0xFF2A2A2A)

private val GreenBg = Color(0xFF0D4D1F)
private val RedBg = Color(0xFF5C1010)

private val GreenText = Color(0xFF4CAF50)
private val RedText = Color(0xFFE05555)

// ROUTE

@Composable
fun GetProductByIdRoute(
    navController: NavController,
    viewModel: GetProductByIdViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.getProductById()
    }

    GetProductByIdScreen(
        navController = navController,
        state = state
    )
}

// SCREEN

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GetProductByIdScreen(
    navController: NavController,
    state: GetProductByIdViewModelState
) {

    var selectedProduct by remember {
        mutableStateOf<ProductInfo?>(null)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {

                        Text(
                            text = "MY CART",
                            color = Gold,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 2.sp
                        )
                    }
                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = Gold
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                )
            )
        },

        containerColor = Color.White

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {


            when {

                state.isLoading -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                        CircularProgressIndicator(
                            color = Gold
                        )
                    }
                }

                state.error.isNotEmpty() -> {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .clip(MaterialTheme.shapes.medium)
                            .background(Color(0xFFFFEBEE))
                            .padding(16.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.Error,
                                contentDescription = null,
                                tint = Color.Red
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text = state.error,
                                color = Color.Red
                            )
                        }
                    }
                }

                state.products.isEmpty() -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Icon(
                                imageVector = Icons.Default.Inventory2,
                                contentDescription = null,
                                tint = Color.LightGray,
                                modifier = Modifier.size(60.dp)
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "No Products Found",
                                color = Color.Gray
                            )
                        }
                    }
                }

                else -> {

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        items(state.products) { product ->

                            ProductCard(
                                product = product,
                                onClick = {
                                    selectedProduct = product
                                }
                            )
                        }
                    }
                }
            }
        }

        selectedProduct?.let { product ->

            ProductDetailDialog(
                product = product,
                onDismiss = {
                    selectedProduct = null
                }
            )
        }
    }
}

// PRODUCT CARD

@Composable
fun ProductCard(
    product: ProductInfo,
    onClick: () -> Unit
) {

    val status =
        product.status.lowercase()

    val statusColor =
        when (status) {
            "accepted" -> GreenText
            "rejected" -> RedText
            else -> Gold
        }

    val statusBg =
        when (status) {
            "accepted" -> GreenBg
            "rejected" -> RedBg
            else -> Color(0xFF1A1400)
        }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        border = CardDefaults.outlinedCardBorder()
    ) {

        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {

                if (!product.image_url.isNullOrEmpty()) {

                    AsyncImage(
                        model = product.image_url,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                } else {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(CardBg),

                        contentAlignment = Alignment.Center
                    ) {

                        Icon(
                            imageVector = Icons.Default.Inventory2,
                            contentDescription = null,
                            tint = Gold,
                            modifier = Modifier.size(60.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .clip(MaterialTheme.shapes.large)
                        .background(statusBg)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {

                    Text(
                        text = product.status,
                        color = statusColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )
                }
            }

            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                Text(
                    text = product.product_name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = product.category,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(10.dp))



                Text(
                    text = "${product.weight} gm • ${product.carat}K",
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onClick,
                    modifier = Modifier.fillMaxWidth(),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = CardBg,
                        contentColor = Gold
                    )
                ) {

                    Text(
                        text = "View Details"
                    )
                }
            }
        }
    }
}

// DIALOG

@Composable
fun ProductDetailDialog(
    product: ProductInfo,
    onDismiss: () -> Unit
) {

    Dialog(
        onDismissRequest = onDismiss
    ) {

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.Black
            )
        ) {

            Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {

                if (!product.image_url.isNullOrEmpty()) {

                    AsyncImage(
                        model = product.image_url,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = product.product_name,
                        color = Gold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    DialogRow("Category", product.category)
                    DialogRow("Metal", product.metal_type)
                    DialogRow("Carat", "${product.carat}K")
                    DialogRow("Weight", "${product.weight} gram")
                    DialogRow("Price", "₹${product.price}")
                    DialogRow("Shop", product.shop_name)
                    DialogRow("Status", product.status)

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth(),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Gold,
                            contentColor = Color.Black
                        )
                    ) {

                        Text(
                            text = "Close",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// DETAIL ROW

@Composable
fun DialogRow(
    title: String,
    value: String
) {

    Column(
        modifier = Modifier.padding(vertical = 6.dp)
    ) {

        Text(
            text = title,
            color = Color.Gray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = value,
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )
    }

    HorizontalDivider(
        color = DividerCol,
        thickness = 0.5.dp,
        modifier = Modifier.padding(vertical = 5.dp)
    )
}