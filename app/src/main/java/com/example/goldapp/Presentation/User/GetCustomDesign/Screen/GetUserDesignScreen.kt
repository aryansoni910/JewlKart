package com.example.goldapp.Presentation.User.GetCustomDesign.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Refresh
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
import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Presentation.User.GetCustomDesign.ViewMOdel.GetUserCustomDesignState
import com.example.goldapp.Presentation.User.GetCustomDesign.ViewMOdel.UserCustomDesignViewModel
import org.koin.androidx.compose.koinViewModel

// ─────────────────────────────────────────────────────────────
// COLORS
// ─────────────────────────────────────────────────────────────

private val Gold = Color(0xFFC9A84C)
private val CardBg = Color(0xFF111111)
private val DividerCol = Color(0xFF2A2A2A)

private val GreenBg = Color(0xFF0D4D1F)
private val RedBg = Color(0xFF5C1010)

private val GreenText = Color(0xFF4CAF50)
private val RedText = Color(0xFFE05555)

// ─────────────────────────────────────────────────────────────
// ROUTE SCREEN
// ─────────────────────────────────────────────────────────────

@Composable
fun GetUserDesignRoute(
    navController: NavController,
    viewModel: UserCustomDesignViewModel = koinViewModel()
) {

    val state by viewModel.designState.collectAsStateWithLifecycle()

    GetUserDesignScreen(
        navController = navController,
        state = state,

    )
}

// ─────────────────────────────────────────────────────────────
// MAIN SCREEN
// ─────────────────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GetUserDesignScreen(
    navController: NavController,
    state: GetUserCustomDesignState,
) {

    var selectedFilter by remember {
        mutableStateOf("All")
    }

    var selectedDesign by remember {
        mutableStateOf<UserCustomDesign?>(null)
    }

    val filters =
        listOf("All", "Pending", "Accepted", "Rejected")

    val filteredDesigns =
        if (selectedFilter == "All") {
            state.data
        } else {
            state.data.filter {
                it.status?.lowercase() == selectedFilter.lowercase()
            }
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
                            text = "JEWEL KART",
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

            // TITLE

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                Text(
                    text = "My Design Orders",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${filteredDesigns.size} requests",
                    color = Color.Gray
                )
            }

            // FILTERS

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(filters) { filter ->

                    val isSelected =
                        selectedFilter == filter

                    val chipBg =
                        when {
                            isSelected && filter == "Accepted" -> GreenBg
                            isSelected && filter == "Rejected" -> RedBg
                            isSelected -> CardBg
                            else -> Color.White
                        }

                    val chipText =
                        when {
                            isSelected && filter == "Accepted" -> GreenText
                            isSelected && filter == "Rejected" -> RedText
                            isSelected -> Gold
                            else -> Color.Gray
                        }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(chipBg)
                            .border(
                                width = if (isSelected) 0.dp else 1.dp,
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
                            color = chipText,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ERROR UI

            if (state.error.isNotEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFFFEBEE))
                        .border(
                            1.dp,
                            Color.Red.copy(alpha = 0.4f),
                            RoundedCornerShape(12.dp)
                        )
                        .padding(14.dp)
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
                            color = Color.Red,
                            fontSize = 13.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
            }

            // LOADING

            when {

                state.loading -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                        CircularProgressIndicator(
                            color = Gold
                        )
                    }
                }

                filteredDesigns.isEmpty() -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Icon(
                                imageVector = Icons.Default.DesignServices,
                                contentDescription = null,
                                tint = Color.LightGray,
                                modifier = Modifier.size(60.dp)
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "No design orders yet",
                                fontSize = 16.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }

                else -> {

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            bottom = 20.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        items(
                            items = filteredDesigns,
                            key = {
                                it.id ?: it.hashCode().toString()
                            }
                        ) { design ->

                            TrackCustomDesignContent(
                                customDesign = design,
                                onVisitClick = {
                                    selectedDesign = design
                                }
                            )
                        }
                    }
                }
            }
        }

        selectedDesign?.let { design ->

            CustomDesignDetailDialog(
                customDesign = design,
                onDismiss = {
                    selectedDesign = null
                }
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────
// DESIGN CARD
// ─────────────────────────────────────────────────────────────

@Composable
fun TrackCustomDesignContent(
    customDesign: UserCustomDesign,
    onVisitClick: () -> Unit
) {

    val status =
        customDesign.status?.lowercase() ?: "pending"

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
                onVisitClick()
            },

        shape = RoundedCornerShape(14.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        border = CardDefaults.outlinedCardBorder()
    ) {

        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            ) {

                if (!customDesign.image_url.isNullOrEmpty()) {

                    AsyncImage(
                        model = customDesign.image_url,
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
                            imageVector = Icons.Default.Diamond,
                            contentDescription = null,
                            tint = Gold,
                            modifier = Modifier.size(50.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(statusBg)
                        .padding(
                            horizontal = 12.dp,
                            vertical = 5.dp
                        )
                ) {

                    Text(
                        text = customDesign.status ?: "Pending",
                        color = statusColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )
                }
            }

            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = customDesign.metal ?: "Unknown",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Text(
                        text = "${customDesign.carat}K",
                        color = Gold,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                if (!customDesign.description.isNullOrEmpty()) {

                    Text(
                        text = customDesign.description,
                        color = Color.Gray,
                        fontSize = 13.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }

                HorizontalDivider()

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Column {

                        Text(
                            text = "Weight",
                            color = Color.Gray,
                            fontSize = 11.sp
                        )

                        Text(
                            text = "${customDesign.gram} gram",
                            color = Gold,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.End
                    ) {

                        Text(
                            text = "Customer",
                            color = Color.Gray,
                            fontSize = 11.sp
                        )

                        Text(
                            text = customDesign.user_name ?: "",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onVisitClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(45.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = CardBg,
                        contentColor = Gold
                    ),

                    shape = RoundedCornerShape(10.dp)
                ) {

                    Text(
                        text = "View Details"
                    )
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────
// DETAIL DIALOG
// ─────────────────────────────────────────────────────────────

@Composable
fun CustomDesignDetailDialog(
    customDesign: UserCustomDesign,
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

                if (!customDesign.image_url.isNullOrEmpty()) {

                    AsyncImage(
                        model = customDesign.image_url,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Design Details",
                        color = Gold,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    DialogDetailRow(
                        title = "Customer",
                        value = customDesign.user_name
                    )

                    DialogDetailRow(
                        title = "Email",
                        value = customDesign.user_email
                    )

                    DialogDetailRow(
                        title = "Metal",
                        value = customDesign.metal
                    )

                    DialogDetailRow(
                        title = "Carat",
                        value = "${customDesign.carat}K"
                    )

                    DialogDetailRow(
                        title = "Weight",
                        value = "${customDesign.gram} gram"
                    )

                    DialogDetailRow(
                        title = "Description",
                        value = customDesign.description
                    )

                    DialogDetailRow(
                        title = "Status",
                        value = customDesign.status
                    )

                    Spacer(modifier = Modifier.height(18.dp))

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

// ─────────────────────────────────────────────────────────────
// DETAIL ROW
// ─────────────────────────────────────────────────────────────

@Composable
fun DialogDetailRow(
    title: String,
    value: String?
) {

    if (value.isNullOrEmpty()) return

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
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )
    }

    HorizontalDivider(
        color = DividerCol,
        thickness = 0.5.dp,
        modifier = Modifier.padding(vertical = 5.dp)
    )
}