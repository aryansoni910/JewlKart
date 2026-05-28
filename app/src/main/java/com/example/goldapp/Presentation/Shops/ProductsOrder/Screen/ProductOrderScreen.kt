package com.example.goldapp.Presentation.Shops.ProductsOrder.Screen


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Pending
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
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Presentation.Shops.ProductsOrder.ViewModel.AcceptOrderViewModel
import com.example.goldapp.Presentation.User.GetAllProducts.ViewModel.GetAllProductsViewModel
import org.koin.androidx.compose.koinViewModel

private val Gold = Color(0xFFC9A84C)
private val CardBg = Color(0xFF111111)

private val GreenBg = Color(0xFF0D4D1F)
private val RedBg = Color(0xFF5C1010)

private val GreenText = Color(0xFF4CAF50)
private val RedText = Color(0xFFE05555)

private val DividerCol = Color(0xFF2A2A2A)

@Composable
fun ProductsOrderScreen(
    navController: NavController,
    acceptOrderViewModel: AcceptOrderViewModel = koinViewModel()
) {

    val state by acceptOrderViewModel.getstate.collectAsState()
    val acceptState by acceptOrderViewModel.state.collectAsState()

    var selectedFilter by remember {
        mutableStateOf("All")
    }

    var selectedItem by remember {
        mutableStateOf<ProductInfo?>(null)
    }

    val filters =
        listOf(
            "All",
            "Pending",
            "Accepted",
            "Rejected"
        )

    LaunchedEffect(Unit) {
        acceptOrderViewModel.acceptgetstate()
    }

    val filteredList =
        if (selectedFilter == "All") {

            state.products

        } else {

            state.products.filter {

                it.status?.lowercase() ==
                        selectedFilter.lowercase()
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Products Orders",
            modifier = Modifier.padding(horizontal = 16.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = "${state.products.count { it.status == "Pending" }} Pending Orders",
            modifier = Modifier.padding(horizontal = 16.dp),
            color = Color.Gray,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(filters) { filter ->

                val isSelected =
                    selectedFilter == filter

                val bgColor = when {

                    isSelected && filter == "Accepted" ->
                        GreenBg

                    isSelected && filter == "Rejected" ->
                        RedBg

                    isSelected ->
                        Color.Black

                    else ->
                        Color.White
                }

                val textColor = when {

                    isSelected && filter == "Accepted" ->
                        GreenText

                    isSelected && filter == "Rejected" ->
                        RedText

                    isSelected ->
                        Gold

                    else ->
                        Color.Gray
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(bgColor)
                        .border(
                            width = 1.dp,
                            color = Color.LightGray,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .clickable {
                            selectedFilter = filter
                        }
                        .padding(
                            horizontal = 16.dp,
                            vertical = 8.dp
                        )
                ) {

                    Text(
                        text = filter,
                        color = textColor,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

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
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = state.error,
                        color = Color.Red
                    )
                }
            }

            filteredList.isEmpty() -> {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "No Orders Found"
                    )
                }
            }

            else -> {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    items(filteredList) { item ->

                        ProductOrderCard(
                            item = item,
                            onViewDetails = {
                                selectedItem = item
                            }
                        )
                    }
                }
            }
        }
    }

    selectedItem?.let {

        ProductOrderDialog(
            item = it,
            acceptOrderViewModel = acceptOrderViewModel,
            onDismiss = {
                selectedItem = null
            }
        )
    }
}

@Composable
fun ProductOrderCard(
    item: ProductInfo,
    onViewDetails: () -> Unit
) {

    val status =
        item.status?.lowercase() ?: "pending"

    val statusColor = when (status) {

        "accepted" ->
            GreenText

        "rejected" ->
            RedText

        else ->
            Gold
    }

    val statusBg = when (status) {

        "accepted" ->
            GreenBg

        "rejected" ->
            RedBg

        else ->
            Color(0xFF1A1400)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBg
        )
    ) {

        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {

                AsyncImage(
                    model = item.image_url,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(statusBg)
                        .padding(
                            horizontal = 10.dp,
                            vertical = 5.dp
                        )
                ) {

                    Text(
                        text = item.status ?: "Pending",
                        color = statusColor,
                        fontSize = 11.sp
                    )
                }
            }

            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                Text(
                    text = "Product name: ${item.product_name ?: ""}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Gold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Username: ${item.user_name}",
                    color = Color.White,
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Phone number: ${item.user_phone?: ""}",
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = Color.LightGray
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedButton(
                    onClick = onViewDetails,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Gold,
                        contentColor = Color.Black
                    )
                ) {

                    Text("View Details")
                }
            }
        }
    }
}

@Composable
fun ProductOrderDialog(
    item: ProductInfo,
    acceptOrderViewModel: AcceptOrderViewModel,
    onDismiss: () -> Unit
) {

    Dialog(
        onDismissRequest = onDismiss
    ) {

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Black
            )
        ) {

            Column {

                AsyncImage(
                    model = item.image_url,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                )

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    DetailRow(
                        label = "Product Name",
                        value = item.product_name ?: ""
                    )

                    DetailRow(
                        label = "Username",
                        value = " ${item.user_name}"
                    )

                    DetailRow(
                        label = "Phone",
                        value = item.user_phone ?: ""
                    )
                    DetailRow(
                        label = "Address",
                        value = item.user_address ?: ""
                    )

                    DetailRow(
                        label = "Status",
                        value = item.status ?: ""
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {

                        Button(

                            onClick = {

                                item.product_id?.let {

                                    acceptOrderViewModel.acceptOrder(
                                        productId = it,
                                        productInfo = item.copy(
                                            status = "Accepted"
                                        )
                                    )
                                }

                                onDismiss()
                            },

                            modifier = Modifier.weight(1f),

                            colors = ButtonDefaults.buttonColors(
                                containerColor = GreenText
                            )
                        ) {

                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null
                            )

                            Spacer(modifier = Modifier.width(5.dp))

                            Text("Accept")
                        }

                        Button(

                            onClick = {

                                item.product_id?.let {

                                    acceptOrderViewModel.acceptOrder(
                                        productId = it,
                                        productInfo = item.copy(
                                            status = "Rejected"
                                        )
                                    )
                                }

                                onDismiss()
                            },

                            modifier = Modifier.weight(1f),

                            colors = ButtonDefaults.buttonColors(
                                containerColor = RedText
                            )
                        ) {

                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = null
                            )

                            Spacer(modifier = Modifier.width(5.dp))

                            Text("Reject")
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Gold,
                            contentColor = Color.Black
                        )
                    ) {

                        Text("Close")
                    }
                }
            }
        }
    }
}

@Composable
fun DetailRow(
    label: String,
    value: String
) {

    Column(
        modifier = Modifier.padding(vertical = 6.dp)
    ) {

        Text(
            text = label,
            color = Color.Gray,
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = value,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
    }

    HorizontalDivider(
        color = DividerCol,
        thickness = 0.5.dp
    )
}