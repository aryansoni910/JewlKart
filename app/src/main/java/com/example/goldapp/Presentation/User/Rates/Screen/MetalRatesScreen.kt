package com.example.goldapp.Presentation.User.Rates.Screen

import android.content.res.Resources
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.goldapp.Presentation.User.Rates.ViewModel.RatesViewModel
import com.example.goldapp.R
import io.ktor.websocket.Frame
import org.koin.androidx.compose.koinViewModel
import java.nio.file.WatchEvent


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MetalRatesScreen(viewModel: RatesViewModel = koinViewModel()) {
    val today = java.time.LocalDate.now()
    val formattedDate = today.format(
        java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy")
    )
    val state = viewModel.ratesState.collectAsStateWithLifecycle()

    // 🔥 THIS IS MISSING
    LaunchedEffect(Unit) {
        viewModel.fetchRates()
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "Today Prices",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            "Last Updated: $formattedDate",
                            fontSize = 16.sp,
                            color = Color.Gray
                        )
                    }
                }
            )
        }
    ) { innnerpadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (state.value.isLoading) {
                LoadingIndicator()
            }
        }

        Column(
            modifier = Modifier
                .padding(innnerpadding)
                .verticalScroll(rememberScrollState())
        ) {

            state.value.goldPrice?.let {
                CustomCard(R.drawable.money,
                    "Gold",
                    "24K",
                    "₹%.2f".format(it))
            }
            state.value.gold22K?.let {
                CustomCard(R.drawable.money, "Gold", "22K", "₹%.2f".format(it))
            }

            state.value.gold18K?.let {
                CustomCard(R.drawable.money, "Gold", "18K", "₹%.2f".format(it))
            }

            state.value.silverPrice?.let {
                CustomCard(R.drawable.silver, "Silver", "99.9%", "₹%.2f".format(it))
            }
        }
    }
}

@Composable
fun CustomCard(image: Int, title: String, carrat: String, price: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp), colors = CardDefaults.cardColors(
            Color.Black
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = image),
                    contentDescription = title,
                    modifier = Modifier
                        .size(50.dp), contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    title, fontSize = 20.sp, fontWeight = FontWeight.Medium, color = Color(
                        0xFFC7B30D
                    )
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    carrat, fontSize = 20.sp, fontWeight = FontWeight.Medium, color = Color(
                        0xFFC7B30D
                    )
                )
            }
            Spacer(modifier = Modifier.height(20.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "Rupees - $price", color = Color(
                        0xFFC7B30D
                    ), modifier = Modifier.padding(start = 10.dp)
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    "1 Gram",
                    color = Color(0xFFC7B30D),
                    modifier = Modifier.padding(start = 10.dp)
                )
            }
        }
    }
}
