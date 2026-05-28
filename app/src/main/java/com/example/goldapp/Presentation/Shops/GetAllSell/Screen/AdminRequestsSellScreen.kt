package com.example.goldapp.Presentation.Shops.GetAllSell.Screen


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Presentation.Shops.GetAllSell.ViewModel.GetAllsellViewModel
import org.koin.androidx.compose.koinViewModel

private val Gold = Color(0xFFC9A84C)
private val CardBg = Color(0xFF111111)
private val InputBg = Color(0xFF1E1E1E)
private val DividerCol = Color(0xFF2A2A2A)

private val GreenBg = Color(0xFF0D4D1F)
private val RedBg = Color(0xFF5C1010)

private val GreenText = Color(0xFF4CAF50)
private val RedText = Color(0xFFE05555)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AdminSellRequestsScreen(
    navController: NavController,
    viewModel: GetAllsellViewModel = koinViewModel()
) {

    val state by viewModel.getsellstate.collectAsState()

    var selectedFilter by remember {
        mutableStateOf("All")
    }

    var selectedItem by remember {
        mutableStateOf<SellModel?>(null)
    }

    val filters =
        listOf("All", "Pending", "Approved", "Rejected")

    LaunchedEffect(Unit) {
        viewModel.getsell()
    }

    val filteredList =
        if (selectedFilter == "All") {

            state.sellList

        } else {

            state.sellList.filter {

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
                text = "Sell Gold Requests",
                modifier = Modifier.padding(horizontal = 16.dp),
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${state.sellList.count { it.status == "Pending" }} Pending Requests",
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

                        isSelected && filter == "Approved" ->
                            GreenBg

                        isSelected && filter == "Rejected" ->
                            RedBg

                        isSelected ->
                            Color.Black

                        else ->
                            Color.White
                    }

                    val textColor = when {

                        isSelected && filter == "Approved" ->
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

                        LoadingIndicator()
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
                            text = "No Sell Requests Found"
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

                            SellRequestCard(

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

            SellDetailDialog(

                item = it,

                viewModel = viewModel,

                onDismiss = {

                    selectedItem = null
                }
            )
        }
    }


@Composable
fun SellRequestCard(
    item: SellModel,
    onViewDetails: () -> Unit
) {

    val status =
        item.status?.lowercase() ?: "pending"

    val statusColor = when (status) {

        "approved" ->
            GreenText

        "rejected" ->
            RedText

        else ->
            Gold
    }

    val statusBg = when (status) {

        "approved" ->
            GreenBg

        "rejected" ->
            RedBg

        else ->
            Color(0xFF1A1400)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp) , colors = CardDefaults.cardColors(Color.Black)
    ) {

        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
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
                    text = item.user_name ?: "",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp, color = Gold
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = item.user_email ?: "",
                    color = Color.Gray,
                    fontSize = 12.sp,
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    SellTag(item.item_type ?: "")
                    SellTag(item.metal_type ?: "")
                    SellTag("${item.weight}g")
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "₹${item.price}",
                    fontWeight = FontWeight.Bold,
                    color = Gold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedButton(
                    onClick = onViewDetails,
                    modifier = Modifier.fillMaxWidth().padding(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.Black , containerColor = Gold
                    )
                ) {

                    Text("View Details")
                }
            }
        }
    }
}

@Composable
fun SellTag(text: String) {

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Gold)
            .padding(
                horizontal = 10.dp,
                vertical = 5.dp
            )
    ) {

        Text(
            text = text,
            color = Color.Black,
            fontSize = 11.sp ,
        )
    }
}

@Composable
fun SellDetailDialog(
    item: SellModel,
    viewModel: GetAllsellViewModel,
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
                        .height(220.dp)
                )

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    AdminDetailRow(
                        label = "Customer",
                        value = item.user_name ?: ""
                    )

                    AdminDetailRow(
                        label = "Email",
                        value = item.user_email ?: ""
                    )

                    AdminDetailRow(
                        label = "Item Type",
                        value = item.item_type ?: ""
                    )

                    AdminDetailRow(
                        label = "Metal",
                        value = item.metal_type ?: ""
                    )

                    AdminDetailRow(
                        label = "Weight",
                        value = "${item.weight} gram"
                    )

                    AdminDetailRow(
                        label = "Price",
                        value = "₹${item.price}"
                    )

                    AdminDetailRow(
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

                                item.id?.let {

                                    viewModel.updateSellStatus(
                                        sellId = it,
                                        status = "Approved"
                                    )
                                }

                                onDismiss()
                            },

                            modifier = Modifier.weight(1f),

                            colors = ButtonDefaults.buttonColors(
                                containerColor = GreenText
                            )
                        ) {

                            Text("Approve")
                        }

                        Button(

                            onClick = {

                                item.id?.let {

                                    viewModel.updateSellStatus(
                                        sellId = it,
                                        status = "Rejected"
                                    )
                                }

                                onDismiss()
                            },

                            modifier = Modifier.weight(1f),

                            colors = ButtonDefaults.buttonColors(
                                containerColor = RedText
                            )
                        ) {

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
fun AdminDetailRow(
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