package com.example.goldapp.Domain.Repo

import android.content.Context
import com.example.goldapp.Domain.Model.GoldResponse
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.Model.ShopResponse
import com.example.goldapp.Domain.Model.SigninRequest
import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Domain.Model.Userinfo

interface Repo {
    suspend fun SignUp(userinfo: Userinfo)

    suspend fun SignIn(userinfo: Userinfo)

    suspend fun ShopSignUp(shopinfo: ShopInfo, context: Context)

    suspend fun ShopSignIn(signinRequest: SigninRequest)

    suspend fun getUserbydata(): Userinfo

    suspend fun logout()

    suspend fun updateUser(userinfo: Userinfo)

    suspend fun getMetalPrice(symbol: String): GoldResponse?
    suspend fun updateShop(
        shopInfo: ShopInfo
    )
    suspend fun Shoplogout()
    suspend fun insertDesign(
        context: Context,
        userCustomDesign: UserCustomDesign
    )
    suspend fun getUsercustomdesign(): List<UserCustomDesign>


    suspend fun getallshopuser(): List<ShopInfo>

    suspend fun uploadSellGold(
        context: Context,
        sellModel: SellModel
    )

    suspend fun getShopData(): ShopResponse
    suspend fun getUserSellGold(): List<SellModel>

    suspend fun getAllSellGold(): List<SellModel>
    suspend fun getAllCustomDesigns(): List<UserCustomDesign>
    suspend fun updateCustomDesignStatus(
        designId: String,
        status: String
    )
    suspend fun updateSellStatus(
        sellId: String,
        status: String
    )
    suspend fun insertProduct(

        context: Context,

        productInfo: ProductInfo

    )
    suspend fun getAllByProducts(): List<ProductInfo>
    suspend fun getAllaccpetProducts(): List<ProductInfo>
    suspend fun getAllProducts(): List<ProductInfo>
    suspend fun updateProduct(
        productId: String , productInfo: ProductInfo
    )
    suspend fun acceptorder(
        productId: String, productInfo: ProductInfo
    )
}