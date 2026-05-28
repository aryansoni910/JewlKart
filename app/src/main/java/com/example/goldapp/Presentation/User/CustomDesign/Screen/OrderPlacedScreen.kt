package com.example.goldapp.Presentation.User.CustomDesign.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.User.UserLogin.Screen.Image
import com.example.goldapp.R

@Composable
fun OrderPlacedScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(painter = painterResource(id = R.drawable.check), contentDescription = null)

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Order Placed !", fontSize = 28.sp)
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Your order has been placed successfully.", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp), colors = ButtonDefaults.buttonColors(Color.Black)) {
            Text(text = "Check Status", color = Color(0xFFE7D00C))
        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedButton(
            onClick = {
                navController.navigate(Routes.UserHome) {
                popUpTo(Routes.UserHome) { inclusive = true }

            }
                      },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp)
        ) {
            Text(text = "Back to Home")
        }
    }

}