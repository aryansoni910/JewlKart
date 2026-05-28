package com.example.goldapp.Presentation.User.AllShopUser.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import coil.compose.AsyncImage

import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Presentation.User.AllShopUser.ViewModel.GetAllShopViewmodel

import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun GetAllShopUserScreen(
    viewmodel: GetAllShopViewmodel = koinViewModel()
) {

    val state by viewmodel.getallShopUserState.collectAsStateWithLifecycle()

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var selectedShop by remember {
        mutableStateOf<ShopInfo?>(null)
    }

    LaunchedEffect(Unit) {
        viewmodel.getallshopuser()
    }

    val filteredShops = remember(searchQuery, state.shops) {

        if (searchQuery.isEmpty()) {
            state.shops
        } else {
            state.shops.filter {

                it.address.contains(
                    searchQuery,
                    ignoreCase = true
                )
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        when {

            state.isLoading -> {

                LoadingIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            state.error.isNotEmpty() -> {

                Text(
                    text = state.error,
                    color = Color.Red,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            else -> {

                Column(
                    modifier = Modifier.fillMaxSize()
                ) {

                    // SEARCH BAR

                    OutlinedTextField(

                        value = searchQuery,

                        onValueChange = {
                            searchQuery = it
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),

                        placeholder = {
                            Text(text = "Search by location")
                        },

                        leadingIcon = {

                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null
                            )
                        },

                        singleLine = true,

                        shape = RoundedCornerShape(18.dp),

                        colors = OutlinedTextFieldDefaults.colors(

                            focusedBorderColor = Color(0xFFD4AF37),

                            unfocusedBorderColor = Color.Gray,

                            focusedTextColor = Color.Black,

                            unfocusedTextColor = Color.Black,

                            cursorColor = Color(0xFFD4AF37)
                        )
                    )

                    // SHOP LIST

                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        items(filteredShops) { shop ->

                            ShopCard(

                                shop = shop,

                                onVisitClick = {
                                    selectedShop = shop
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    // DIALOG

    selectedShop?.let { shop ->

        AlertDialog(

            onDismissRequest = {
                selectedShop = null
            }, containerColor = Color.Black,

            confirmButton = {

                TextButton(
                    onClick = {
                        selectedShop = null
                    }, colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD4AF37),
                    )) {

                    Text("Close", color = Color.Black)
                }
            },

            title = {

                Text(
                    text = shop.shopname,
                    fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37)
                )
            },

            text = {

                Column {

                    AsyncImage(
                        model = shop.shopimage.toString(),
                        contentDescription = null,

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),

                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text("Owner : ${shop.ownername}", color = Color(0xFFD4AF37))

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Email : ${shop.email}", color = Color(0xFFD4AF37))

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Phone : ${shop.phone}", color = Color(0xFFD4AF37))

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Address : ${shop.address}", color = Color(0xFFD4AF37))
                }
            }
        )
    }
}

@Composable
fun ShopCard(
    shop: ShopInfo,
    onVisitClick: () -> Unit
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 10.dp),

        shape = RoundedCornerShape(26.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Black
        )
    ) {

        Column {

            AsyncImage(

                model = shop.shopimage.toString(),

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),

                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(

                    text = shop.shopname,

                    color = Color(0xFFD4AF37),

                    fontSize = 22.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(

                    text = shop.address,

                    color = Color(0xFFD4AF37),

                    fontSize = 16.sp
                )
            }

            Row(
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {

                CategoryChip("Gold")

                Spacer(modifier = Modifier.width(10.dp))

                CategoryChip("Silver")
            }

            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),

                horizontalArrangement = Arrangement.End
            ) {

                Button(

                    onClick = {
                        onVisitClick()
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD4AF37)
                    )
                ) {

                    Text(
                        text = "Visit Shop",
                        color = Color.Black
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryChip(
    text: String
) {

    Box(

        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color.LightGray)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {

        Text(
            text = text,
            color = Color.DarkGray
        )
    }
}