package com.example.goldapp.Presentation.User.TrackSell.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Presentation.User.TrackSell.ViewModel.TrackSellViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun TrackSellScreen(
    viewModel: TrackSellViewModel = koinViewModel(),
    navController: NavController
) {

    val state = viewModel.tracksell.collectAsState()

    var selectedSell by remember {
        mutableStateOf<SellModel?>(null)
    }

    LaunchedEffect(Unit) {
        viewModel.tracksell()
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Track Sell",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFC7B30D)
                    )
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
                            tint = Color(0xFFC7B30D)
                        )
                    }
                },

                actions = {

                    Icon(
                        imageVector = Icons.Default.TrackChanges,
                        contentDescription = null,
                        tint = Color(0xFFC7B30D),
                        modifier = Modifier.padding(end = 10.dp)
                    )
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                )
            )
        }

    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF2EDF2))
        ) {

            when {

                state.value.loading -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                            LoadingIndicator()
                    }
                }

                state.value.error != null -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = state.value.error!!,
                            color = Color.Red
                        )
                    }
                }

                state.value.data.isEmpty() -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "No Sell Data Found",
                            fontSize = 18.sp,
                            color = Color.Gray
                        )
                    }
                }

                else -> {

                    LazyColumn {

                        items(state.value.data) { sellItem ->

                            TrackSellContent(

                                sellModel = sellItem,

                                onVisitClick = {

                                    selectedSell = sellItem
                                }
                            )
                        }
                    }
                }
            }
        }

        // ALERT DIALOG
        if (selectedSell != null) {

            SellDetailsDialog(

                sellModel = selectedSell!!,

                onDismiss = {

                    selectedSell = null
                }
            )
        }
    }
}

@Composable
fun TrackSellContent(
    modifier: Modifier = Modifier,
    sellModel: SellModel,
    onVisitClick: () -> Unit
) {

    // STATUS COLOR
    val cardColor =
        when (sellModel.status?.lowercase()) {

            "accepted" -> Color(0xFF0D4D1F)

            "rejected" -> Color(0xFF5C1010)

            else -> Color.Black
        }

    Card(

        modifier = modifier
            .fillMaxWidth()
            .padding(10.dp)
            .clickable {

                onVisitClick()
            },

        shape = RoundedCornerShape(16.dp),

        colors = CardDefaults.cardColors(
            containerColor = cardColor
        )
    ) {

        Column {

            // TOP SECTION
            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),

                verticalAlignment = Alignment.CenterVertically
            ) {

                // IMAGE
                Box(

                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(10.dp))
                ) {

                    AsyncImage(

                        model = sellModel.image_url,

                        contentDescription = null,

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // LEFT
                Column {

                    Text(
                        text = sellModel.metal_type ?: "",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFCBB808)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = sellModel.item_type ?: "",
                        fontSize = 14.sp,
                        color = Color.LightGray
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // RIGHT
                Column(
                    horizontalAlignment = Alignment.End
                ) {

                    Text(
                        text = "₹ ${sellModel.price}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFCBB808)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = sellModel.status ?: "",
                        fontSize = 14.sp,
                        color = Color.White
                    )
                }
            }

            HorizontalDivider(
                thickness = 1.dp,
                color = Color.DarkGray
            )

            // BOTTOM
            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),

                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {

                    Text(
                        text = "Weight",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "${sellModel.weight} gram",
                        color = Color(0xFFCBB808),
                        fontWeight = FontWeight.Bold
                    )
                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {

                    Text(
                        text = "User",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = sellModel.user_name ?: "",
                        color = Color(0xFFCBB808),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun SellDetailsDialog(
    sellModel: SellModel,
    onDismiss: () -> Unit
) {

    AlertDialog(

        onDismissRequest = {
            onDismiss()
        },

        confirmButton = {

            TextButton(
                onClick = {
                    onDismiss()
                }
            ) {

                Text(
                    text = "Close",
                    color = Color(0xFFCBB808)
                )
            }
        },

        containerColor = Color.Black,

        title = {

            Text(
                text = "Sell Details",
                color = Color(0xFFCBB808),
                fontWeight = FontWeight.Bold
            )
        },

        text = {

            Column {

                AsyncImage(

                    model = sellModel.image_url,

                    contentDescription = null,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(12.dp)),

                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(16.dp))

                DetailRow("User Name", sellModel.user_name)
                DetailRow("User Email", sellModel.user_email)
                DetailRow("Metal", sellModel.metal_type)
                DetailRow("Item", sellModel.item_type)
                DetailRow("Weight", "${sellModel.weight} gram")
                DetailRow("Price", "₹ ${sellModel.price}")
                DetailRow("Status", sellModel.status)
                DetailRow("Created At", sellModel.created_at)
            }
        }
    )
}

@Composable
fun DetailRow(
    title: String,
    value: String?
) {

    Column(
        modifier = Modifier.padding(vertical = 6.dp)
    ) {

        Text(
            text = title,
            color = Color.Gray,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = value ?: "",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}