package com.example.goldapp.Presentation.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.goldapp.Presentation.Calculator.Screen.CalculatorScreen
import com.example.goldapp.Presentation.GetStarted.ChoiceScreen
import com.example.goldapp.Presentation.Shops.Home.Screen.ShopHomeScreen
import com.example.goldapp.Presentation.Shops.ShopSignUp.Screen.ShopInformationScreen
import com.example.goldapp.Presentation.Shops.ShopSignUp.Screen.ShopSignUpScreen
import com.example.goldapp.Presentation.User.AbooutUs.AboutUsScreen
import com.example.goldapp.Presentation.User.CustomDesign.Screen.OrderPlacedScreen
import com.example.goldapp.Presentation.User.GetCustomDesign.Screen.GetUserDesignRoute
import com.example.goldapp.Presentation.User.GetCustomDesign.Screen.GetUserDesignScreen
import com.example.goldapp.Presentation.User.ProductOrder.Screen.GetProductByIdRoute
import com.example.goldapp.Presentation.User.ProductOrder.Screen.GetProductByIdScreen
import com.example.goldapp.Presentation.User.SellGold.Screen.SellGoldScreen
import com.example.goldapp.Presentation.User.TrackSell.Screen.TrackSellScreen
import com.example.goldapp.Presentation.User.UserHome.Screen.UserHome
import com.example.goldapp.Presentation.User.UserLogin.Screen.ShopLoginScreen
import com.example.goldapp.Presentation.User.UserLogin.Screen.UserLoginScreen
import com.example.goldapp.Presentation.User.UserSignUp.Screen.UserSignUpScreen

@Composable
fun AppState()  {

    val navController = rememberNavController()

    NavHost(navController = navController , startDestination = Routes.GetStarted){
        composable <Routes.GetStarted>{
            ChoiceScreen(
                modifier = Modifier , navController
            )
        }
        composable <Routes.UserLogin>{
            UserLoginScreen( navController )
        }

        composable <Routes.UserSIgnUp>{
            UserSignUpScreen(navController)
        }

        composable <Routes.ShopLogin>{
            ShopLoginScreen(navController)
        }
        composable <Routes.ShopSignUp>{
            ShopSignUpScreen(navController)
        }
        composable <Routes.ShopInformation>{
            ShopInformationScreen(navController)
        }
        composable < Routes.UserHome>{
            UserHome(navController)
        }

        composable <Routes.OrderSucess>{
            OrderPlacedScreen(navController)
        }

        composable<Routes.Calculator> {
            CalculatorScreen(navController)
        }

        composable<Routes.AboutUs> {
            AboutUsScreen(navController)
        }

        composable<Routes.SellGold> {
            SellGoldScreen(navController =navController)
        }

        composable<Routes.tracksell> {
            TrackSellScreen(navController =navController)
        }

        composable<Routes.getCustomDesign> {
            GetUserDesignRoute(navController = navController)
        }

        composable<Routes.ShopHome> {
            ShopHomeScreen(navController)
        }
        composable<Routes.GetProductById> {
            GetProductByIdRoute(navController = navController)
        }
    }
}