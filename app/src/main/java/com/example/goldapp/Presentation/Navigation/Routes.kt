package com.example.goldapp.Presentation.Navigation

import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    object GetStarted : Routes()

    @Serializable
    object UserLogin : Routes()

    @Serializable
    object UserSIgnUp
    @Serializable
    object ShopLogin : Routes()

    @Serializable
    object ShopSignUp : Routes()
    @Serializable
        object ShopInformation

    @Serializable
    object UserHome : Routes()
    @Serializable
    object OrderSucess : Routes()
    @Serializable
    object Calculator : Routes()
    @Serializable
    object AboutUs : Routes()
    @Serializable
    object SellGold : Routes()
    @Serializable
    object tracksell : Routes()
    @Serializable
    object getCustomDesign : Routes()
    @Serializable
    object ShopHome : Routes()
  @Serializable
  object GetProductById : Routes()
}

