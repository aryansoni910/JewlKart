package com.example.goldapp.Presentation.User.SellGold.Screen

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.User.Rates.ViewModel.RatesViewModel
import com.example.goldapp.Presentation.User.SellGold.ViewModel.SellViewModel
import com.example.goldapp.Presentation.User.UserHome.Screen.NavigationItem
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SellGoldScreen(
    viewModel: RatesViewModel = koinViewModel(),
    viewModel2: SellViewModel = koinViewModel(), navController: NavController
) {

    val today = java.time.LocalDate.now()
    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }
    val context = LocalContext.current

    val sellstate = viewModel2.sellState.collectAsState()
    LaunchedEffect(key1 = sellstate.value.success) {
        sellstate.value.success?.let {

            Toast.makeText(context, "Successfully Sell Request ", Toast.LENGTH_SHORT).show()
            navController.navigate(Routes.OrderSucess) {
                popUpTo(Routes.OrderSucess) { inclusive = true }
            }
        }
    }

    LaunchedEffect(key1 = sellstate.value.error) {
        sellstate.value.error?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
        }
    }
    LaunchedEffect(Unit) {
        viewModel.fetchRates()
    }


    val formattedDate = today.format(
        java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy")
    )
    val ratesState by viewModel.ratesState.collectAsState()

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->

        imageUri = uri
    }
    // MAIN SCREEN STATE
    var selectedItem by remember {
        mutableStateOf("Necklace")
    }
    var weight by remember {
        mutableStateOf("")
    }

    var selectedMetal by remember {
        mutableStateOf("Gold")
    }
    var showDialog by remember {
        mutableStateOf(false)
    }


    val goldRate = ratesState.goldPrice ?: 0.0

    val formattedPrice = "₹%.2f".format(goldRate)

    var silverRate = ratesState.silverPrice ?: 0.0
    val formattedSilverPrice = "₹%.2f".format(silverRate)

    val weightDouble = weight.toDoubleOrNull() ?: 0.0
    var selectedprice = if (selectedMetal == "Gold") goldRate else silverRate

    var totalPrice =
        selectedprice * weightDouble

    var finalPrice = totalPrice - (totalPrice * 0.10)


    Scaffold(topBar = {
        TopAppBar(
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Sell",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFC7B30D)
                    )
                }
            }, actions = {
                Icon(
                    imageVector = Icons.Default.Sell,
                    contentDescription = "Info",
                    tint = Color(0xFFC7B30D)
                )
            },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = null,
                        tint = Color(0xFFC7B30D)
                    )
                }
            }, colors = TopAppBarDefaults.largeTopAppBarColors(Color.Black)
        )
    }) { innerPadding ->

        if (ratesState.isLoading || sellstate.value.loading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                LoadingIndicator()
            }
        }



        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(
                    rememberScrollState()
                )
        ) {


            TopCard(
                price = if (selectedMetal == "Gold") formattedPrice else formattedSilverPrice,
                lastDate = formattedDate
            )


            ItemTypeCard(
                selectedItem = selectedItem,
                onItemSelected = {
                    selectedItem = it
                }
            )


            MetalTypeCard(
                selectedItem = selectedMetal,
                onItemSelected = {
                    selectedMetal = it
                }
            )

            Gramcard(value = weight, onValueChange = { weight = it })



            price(price = finalPrice.toString())


            UploadImageBox(
                imageUri = imageUri,
                onClick = {
                    launcher.launch("image/*")
                }
            )


            Button {
                showDialog = true
            }

        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = {
                    showDialog = false
                },
                title = {

                    Text(
                        "Are you sure you want to sell this product?"
                    )
                }, confirmButton = {
                    TextButton(onClick = {

                        if (imageUri != null && weight.isNotEmpty()) {
                            val sellModel = SellModel(

                                item_type = selectedItem,

                                metal_type = selectedMetal,

                                weight = weight,

                                price = finalPrice.toString(),

                                image_url = imageUri!!.toString(),

                                status = "Pending"
                            )

                            viewModel2.sell(sellModel, context)
                            showDialog = false
                        } else {
                            Toast.makeText(
                                context,
                                "Please fill all the fields",
                                Toast.LENGTH_SHORT
                            ).show()
                            showDialog = false
                        }
                    }) {
                        Text("Ok")
                    }
                }, dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("Cancel")
                    }
                }

            )
        }
    }
}

@Composable
fun TopCard(price: String, lastDate: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(Color(0xFF141414))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text("TODAY BUYING RATE", fontSize = 18.sp, color = Color.Gray)
                Spacer(modifier = Modifier.weight(1f))
                Text("Last Updated", fontSize = 16.sp, color = Color.Gray)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text(
                    "${price},/gram (24k)", fontSize = 18.sp, color = Color(0xFFC7B30D)
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    " ${lastDate}", fontSize = 14.sp, color = Color(0xFFC7B30D)
                )
            }
        }
    }
}

@Composable
fun ItemTypeCard(
    selectedItem: String,
    onItemSelected: (String) -> Unit
) {

    val items = listOf(
        "Necklace",
        "Ring",
        "Bangle",
        "Coin / Bar"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .background(
                color = Color(0xFF141414),
                shape = RoundedCornerShape(10.dp)
            )

    ) {

        Text(
            text = "ITEM TYPE",
            color = Color(0xFFC7B30D),
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally)
                .padding(10.dp),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items.chunked(2).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { item ->
                        val isSelected = selectedItem == item
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .height(80.dp)
                                .clickable {
                                    onItemSelected(item)
                                },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) Color(0xFFC7B30D) else Color(
                                    0xFF1E1E1E
                                )
                            )
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = if (isSelected) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                                    contentDescription = null,
                                    tint = if (isSelected) Color.Black else Color.Gray
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = item,
                                    color = if (isSelected) Color.Black else Color.Gray,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 18.sp
                                )
                            }
                        }
                    }
                    if (rowItems.size < 2) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}


@Composable
fun MetalTypeCard(
    selectedItem: String,
    onItemSelected: (String) -> Unit
) {

    val items = listOf(
        "Gold",
        "Silver"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .background(
                color = Color(0xFF141414),

                )

    ) {

        Text(
            text = "METAL TYPE",
            color = Color(0xFFC7B30D),
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally)
                .padding(10.dp),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items.chunked(2).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { item ->
                        val isSelected = selectedItem == item
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .height(80.dp)
                                .clickable {
                                    onItemSelected(item)
                                },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) Color(0xFFC7B30D) else Color(
                                    0xFF1E1E1E
                                )
                            )
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = if (isSelected) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                                    contentDescription = null,
                                    tint = if (isSelected) Color.Black else Color.Gray
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = item,
                                    color = if (isSelected) Color.Black else Color.Gray,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 18.sp
                                )
                            }
                        }
                    }
                    if (rowItems.size < 2) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun Gramcard(
    value: String, onValueChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .background(
                color = Color(0xFF141414),
                shape = RoundedCornerShape(10.dp)
            )
    ) {
        Text(
            "WEIGHT (GRAMS)", modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp), color = Color(0xFFC7B30D)
        )

        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .fillMaxWidth(0.80F)
                    .padding(start = 10.dp, end = 10.dp, bottom = 5.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFF1E1E1E),
                    focusedContainerColor = Color(0xFF1E1E1E),
                    unfocusedTextColor = Color(0xFFC7B30D),
                    focusedTextColor = Color(0xFFC7B30D)
                ),
                shape = RoundedCornerShape(10.dp),
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                ),
                placeholder = { Text("Enter weight in grams") }
            )
            Text("grams", modifier = Modifier.padding(10.dp), color = Color.Gray)
        }

    }

}

@Composable
fun UploadImageBox(
    imageUri: Uri?,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .padding(10.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF141414))
            .border(
                width = 1.dp,
                color = Color(0xFFC7B30D),
                shape = RoundedCornerShape(20.dp)
            )
            .clickable {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {

        // IF IMAGE EXISTS
        if (imageUri != null) {

            AsyncImage(
                model = imageUri,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

        }

        // IF IMAGE NOT EXISTS
        else {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = null,
                    tint = Color(0xFFC7B30D),
                    modifier = Modifier.size(40.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Tap to upload photo",
                    color = Color(0xFFC7B30D),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "PNG, JPG supported",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun price(price: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .background(Color(0xFF141414), shape = RoundedCornerShape(10.dp))
    ) {
        Text(
            text = "PRICE",
            color = Color(0xFFC7B30D),
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        )

        OutlinedTextField(
            value = price.toString(),
            onValueChange = {}, readOnly = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp), colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFF1E1E1E),
                focusedContainerColor = Color(0xFF1E1E1E),
                unfocusedTextColor = Color(0xFFC7B30D),
                focusedTextColor = Color(0xFFC7B30D)
            ), shape = RoundedCornerShape(10.dp)
        )

    }
}

@Composable
fun Button(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFC7B30D),
        )
    ) {
        Text(text = "Submit Sell Request", color = Color.Black)
    }
}