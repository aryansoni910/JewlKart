package com.example.goldapp.Data.RepoImpl

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.ui.platform.LocalContext
import com.example.goldapp.Data.Network.KtorClient
import com.example.goldapp.Domain.Model.GoldResponse
import com.example.goldapp.Domain.Model.ProductInfo
import com.example.goldapp.Domain.Model.SellModel
import com.example.goldapp.Domain.Model.ShopInfo
import com.example.goldapp.Domain.Model.ShopResponse
import com.example.goldapp.Domain.Model.SigninRequest
import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Domain.Model.Userinfo
import com.example.goldapp.Domain.Repo.Repo
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.OtpType
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.providers.builtin.Phone
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.storage.storage
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.parameter
import io.ktor.client.request.url
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.double
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import okio.Path.Companion.toPath

class RepoImpl(private val client: SupabaseClient) : Repo {

    override suspend fun SignUp(userinfo: Userinfo) {

        try {
            client.auth.signUpWith(Email) {
                email = userinfo.email
                password = userinfo.password
            }

            val user = client.auth.currentUserOrNull()

            println("DEBUG USER: $user")

            if (user == null) {
                throw Exception("User is NULL → Turn OFF email confirmation")
            }

            val data = mapOf(
                "user_id" to user.id,
                "name" to userinfo.name,
                "email" to userinfo.email,
                "phone" to userinfo.phone,
                "address" to userinfo.address
            )

            client.from("users").insert(data)

            println("INSERT SUCCESS")

        } catch (e: Exception) {
            throw Exception("ERROR: ${e.message}")
        }
    }

    override suspend fun SignIn(userinfo: Userinfo) {
        client.auth.signInWith(Email) {
            email = userinfo.email
            password = userinfo.password
        }


    }

    override suspend fun ShopSignUp(
        shopinfo: ShopInfo,
        context: Context
    ) {
        try {
            // 1️⃣ Signup
            client.auth.signUpWith(Email) {
                email = shopinfo.email
                password = shopinfo.password
            }

            // 2️⃣ Login (VERY IMPORTANT 🔥)
            client.auth.signInWith(Email) {
                email = shopinfo.email
                password = shopinfo.password
            }

            // 3️⃣ Ensure session ready
            kotlinx.coroutines.delay(500)

            val user = client.auth.currentUserOrNull()
                ?: throw Exception("User not logged in")

            println("AUTH UID: ${user.id}")

            // 4️⃣ Image → ByteArray
            val bytes = context.contentResolver
                .openInputStream(shopinfo.shopimage)
                ?.use { it.readBytes() }
                ?: throw Exception("Image not found")

            // 5️⃣ File name
            val fileName = "shops/${user.id}_${System.currentTimeMillis()}.jpg"

            // 6️⃣ Upload
            client.storage
                .from("shop-images")
                .upload(fileName, bytes) {
                    upsert = true
                    contentType = ContentType.Image.JPEG
                }

            val imageUrl = client.storage
                .from("shop-images")
                .publicUrl(fileName)

            // 7️⃣ Insert DB
            val data = mapOf(
                "user_id" to user.id,
                "shopname" to shopinfo.shopname,
                "ownername" to shopinfo.ownername,
                "email" to shopinfo.email,
                "phone" to shopinfo.phone,
                "address" to shopinfo.address,
                "shopimage" to imageUrl
            )

            client.from("shops").insert(data)

        } catch (e: Exception) {
            throw Exception(e.message ?: "Signup failed")
        }
    }

    override suspend fun ShopSignIn(signinRequest: SigninRequest) {
        client.auth.signInWith(Email) {
            email = signinRequest.email
            password = signinRequest.password
        }
    }

    override suspend fun updateShop(shopInfo: ShopInfo) {

        try {

            val currentUser =
                client.auth.currentUserOrNull()
                    ?: throw Exception("User not logged in")

            val userId = currentUser.id

            println("CURRENT USER ID = $userId")

            val updateData = mapOf(
                "shopname" to shopInfo.shopname,
                "ownername" to shopInfo.ownername,
                "email" to shopInfo.email,
                "phone" to shopInfo.phone,
                "address" to shopInfo.address,
                "shopimage" to (shopInfo.shopimage.toString())
            )

            val result = client
                .from("shops")
                .update(updateData) {
                    select()
                    filter {
                        eq("user_id", userId)
                    }
                }

            println("SHOP UPDATED SUCCESSFULLY")
            println("RESULT = $result")

        } catch (e: Exception) {

            println("UPDATE ERROR = ${e.message}")

            throw Exception(e.message ?: "Failed to update shop")
        }
    }

    override suspend fun getShopData(): ShopResponse {

        try {

            val currentUser =
                client.auth.currentUserOrNull()
                    ?: throw Exception("User not logged in")

            val userId = currentUser.id

            println("CURRENT USER ID = $userId")

            val response =
                client
                    .from("shops")
                    .select {

                        filter {

                            eq("user_id", userId)
                        }

                    }
                    .decodeList<ShopResponse>()
                    .first()

            return response

        } catch (e: Exception) {

            throw Exception(
                e.message ?: "Failed to fetch shop"
            )
        }
    }

    override suspend fun getUserbydata(): Userinfo {
        try {
            // 1️⃣ Get current logged-in user
            val user = client.auth.currentUserOrNull()
                ?: throw Exception("User not logged in")

            // 2️⃣ Fetch from DB using user_id
            val result = client
                .from("users")
                .select {
                    filter {
                        eq("user_id", user.id)
                    }
                }
                .decodeSingle<Userinfo>()

            return result

        } catch (e: Exception) {
            throw Exception("Fetch Failed: ${e.message}")
        }


    }

    override suspend fun updateUser(userinfo: Userinfo) {
        try {
            val user = client.auth.currentUserOrNull()
                ?: throw Exception("User not logged in")

            val data = mapOf(
                "name" to userinfo.name,
                "email" to userinfo.email,
                "phone" to userinfo.phone,
                "address" to userinfo.address
            )

            client
                .from("users")
                .update(data) {
                    filter {
                        eq("user_id", user.id)
                    }
                }

        } catch (e: Exception) {
            throw Exception("Update Failed: ${e.message}")
        }
    }

    override suspend fun getMetalPrice(symbol: String): GoldResponse? {

        return try {

            val response: HttpResponse = KtorClient.client.get(
                "https://api.gold-api.com/price/$symbol"
            )

            val body = response.bodyAsText()

            Log.d("API_RESPONSE", body)

            Json {
                ignoreUnknownKeys = true
            }.decodeFromString<GoldResponse>(body)

        } catch (e: Exception) {

            Log.d("API_ERROR", e.message.toString())

            e.printStackTrace()

            null
        }
    }

    override suspend fun insertDesign(
        context: Context,
        userCustomDesign: UserCustomDesign
    ) {

        // CURRENT USER
        val currentUser =
            client.auth.currentUserOrNull()
                ?: throw Exception("User not logged in")

        val userId = currentUser.id
        val userEmail = currentUser.email ?: ""

        println("CURRENT USER ID = $userId")

        var imageUrl = ""

        // IMAGE UPLOAD
        if (userCustomDesign.image_url != null) {

            val bucket =
                client.storage.from("designs")

            val uri =
                Uri.parse(userCustomDesign.image_url)

            val bytes =
                context.contentResolver
                    .openInputStream(uri)
                    ?.readBytes()

            val fileName =
                "designs/${userId}_${System.currentTimeMillis()}.jpg"

            if (bytes != null) {

                bucket.upload(
                    path = fileName,
                    data = bytes
                )

                imageUrl =
                    bucket.publicUrl(fileName)
            }
        }

        // GET USER DATA
        val userData =
            client
                .from("users")
                .select {

                    filter {

                        eq("user_id", userId)
                    }
                }
                .decodeSingleOrNull<Userinfo>()

        // CREATE MODEL
        val designData = UserCustomDesign(

            user_id = userId,

            user_name = userData?.name ?: "",

            user_email = userData?.email ?: userEmail,

            metal = userCustomDesign.metal,

            gram = userCustomDesign.gram,

            carat = userCustomDesign.carat,

            image_url = imageUrl,

            description = userCustomDesign.description,

            status = "Pending"
        )

        // INSERT INTO SUPABASE
        client
            .from("designs")
            .insert(designData)

        println("DESIGN INSERTED SUCCESS")
    }


    override suspend fun getallshopuser(): List<ShopInfo> {
        return try {

            val response = client
                .from("shops")
                .select()

            println("RAW RESPONSE = $response")

            val decoded = response.decodeList<ShopResponse>()

            println("DECODED = $decoded")

            decoded.map {

                ShopInfo(
                    shopname = it.shopname,
                    ownername = it.ownername,
                    email = it.email,
                    password = it.password,
                    address = it.address,
                    phone = it.phone,
                    shopimage = Uri.parse(it.shopimage)
                )
            }

        } catch (e: Exception) {

            e.printStackTrace()

            emptyList()
        }
    }

    override suspend fun getUsercustomdesign(): List<UserCustomDesign> {

        return try {

            val currentUser =
                client.auth.currentUserOrNull()

            println("CURRENT USER = $currentUser")

            val userId =
                currentUser?.id ?: ""

            println("USER ID = $userId")

            val response =
                client
                    .from("designs")
                    .select {

                        filter {

                            eq("user_id", userId)
                        }

                        order(
                            column = "created_at",
                            order = Order.DESCENDING
                        )
                    }

            println("RAW RESPONSE = $response")

            val decoded =
                response.decodeList<UserCustomDesign>()

            println("DECODED DESIGNS = $decoded")

            decoded

        } catch (e: Exception) {

            e.printStackTrace()

            println("SELL ERROR = ${e.message}")

            emptyList()
        }
    }

    override suspend fun uploadSellGold(
        context: Context,
        sellModel: SellModel
    ) {

        val currentUser =
            client.auth.currentUserOrNull()
                ?: throw Exception("User not logged in")

        val userId = currentUser.id
        val userEmail = currentUser.email ?: ""

        var imageUrl = ""

        if (sellModel.image_url != null) {

            val bucket =
                client.storage.from("gold_images")

            val uri =
                Uri.parse(sellModel.image_url)

            val bytes =
                context.contentResolver
                    .openInputStream(uri)
                    ?.readBytes()

            val fileName =
                "${System.currentTimeMillis()}.jpg"

            if (bytes != null) {

                bucket.upload(
                    path = fileName,
                    data = bytes
                )

                imageUrl =
                    bucket.publicUrl(fileName)
            }
        }

        val userData =
            client
                .from("users")
                .select {

                    filter {
                        eq("user_id", userId)
                    }
                }
                .decodeSingleOrNull<Userinfo>()

        val data = mapOf(

            "user_id" to userId,

            "user_name" to (userData?.name ?: ""),

            "user_email" to (userData?.email ?: userEmail),

            "item_type" to sellModel.item_type,

            "metal_type" to sellModel.metal_type,

            "weight" to sellModel.weight,

            "price" to sellModel.price,

            "image_url" to imageUrl,

            "status" to "Pending"
        )

        client
            .from("sell_gold")
            .insert(data)

        println("SELL INSERTED SUCCESS")
    }


    override suspend fun getUserSellGold(): List<SellModel> {

        return try {

            val currentUser =
                client.auth.currentUserOrNull()

            println("CURRENT USER = $currentUser")

            val userId =
                currentUser?.id ?: ""

            println("USER ID = $userId")

            val response =
                client
                    .from("sell_gold")
                    .select {

                        filter {

                            eq("user_id", userId)
                        }

                        order(
                            column = "created_at",
                            order = Order.DESCENDING
                        )
                    }

            val decoded =
                response.decodeList<SellModel>()

            println("SELL DATA = $decoded")

            decoded

        } catch (e: Exception) {

            e.printStackTrace()

            println("SELL ERROR = ${e.message}")

            emptyList()
        }
    }

    override suspend fun updateCustomDesignStatus(
        designId: String,
        status: String
    ) {

        try {

            client
                .from("designs")
                .update(
                    {
                        set("status", status)
                    }
                ) {

                    filter {

                        eq("id", designId)
                    }
                }

            println("STATUS UPDATED SUCCESS")

        } catch (e: Exception) {

            e.printStackTrace()

            println("STATUS UPDATE ERROR = ${e.message}")
        }
    }

    override suspend fun getAllCustomDesigns(): List<UserCustomDesign> {

        return withContext(Dispatchers.IO) {

            try {

                val response =
                    client
                        .from("designs")
                        .select {

                            order(
                                column = "created_at",
                                order = Order.DESCENDING
                            )
                        }

                println("RAW RESPONSE = $response")

                val decoded =
                    response.decodeList<UserCustomDesign>()

                println("ALL DESIGNS = $decoded")

                decoded

            } catch (e: Exception) {

                e.printStackTrace()

                println("DESIGN ERROR = ${e.message}")

                emptyList()
            }
        }
    }

    override suspend fun getAllSellGold(): List<SellModel> {

        return withContext(Dispatchers.IO) {

            try {

                val response =
                    client
                        .from("sell_gold")
                        .select {

                            order(
                                column = "created_at",
                                order = Order.DESCENDING
                            )
                        }

                val decoded =
                    response.decodeList<SellModel>()

                println("ALL SELL DATA = $decoded")

                decoded

            } catch (e: Exception) {

                e.printStackTrace()

                emptyList()
            }
        }
    }

    override suspend fun updateSellStatus(
        sellId: String,
        status: String
    ) {

        try {

            client
                .from("sell_gold")
                .update(
                    {
                        set("status", status)
                    }
                ) {

                    filter {

                        eq("id", sellId)
                    }
                }

            println("SELL STATUS UPDATED")

        } catch (e: Exception) {

            e.printStackTrace()

            println("SELL STATUS ERROR = ${e.message}")
        }
    }

    override suspend fun logout() {
        client.auth.signOut()
    }

    override suspend fun insertProduct(
        context: Context,
        productInfo: ProductInfo
    ) {

        try {

            // CURRENT USER
            val currentUser =
                client.auth.currentUserOrNull()
                    ?: throw Exception("User not logged in")

            val userId = currentUser.id

            println("CURRENT USER ID = $userId")

            var imageUrl = ""

            // IMAGE UPLOAD
            if (productInfo.image_url != null) {

                val bucket =
                    client.storage
                        .from("products_image")

                val uri =
                    Uri.parse(productInfo.image_url)

                val bytes =
                    context.contentResolver
                        .openInputStream(uri)
                        ?.readBytes()

                val fileName =
                    "products/${userId}_${System.currentTimeMillis()}.jpg"

                if (bytes != null) {

                    bucket.upload(
                        path = fileName,
                        data = bytes
                    )

                    imageUrl =
                        bucket.publicUrl(fileName)
                }
            }

            // GET SHOP DATA
            val shopData =
                client
                    .from("shops")
                    .select {
                        filter {
                            eq("user_id", userId)
                        }
                    }
                    .decodeSingleOrNull<ShopResponse>()

            if (shopData == null) {

                throw Exception("Shop not found")
            }

            // FINAL PRODUCT DATA
            val productData = ProductInfo(

                shop_id = shopData.id,

                // product name from textfield
                shop_name = (shopData.shopname ?: ""),

                product_name = productInfo.product_name,

                category = productInfo.category,

                metal_type = productInfo.metal_type,

                carat = productInfo.carat,

                weight = productInfo.weight,

                price = productInfo.price,

                image_url = imageUrl,

                status = productInfo.status
            )

            // INSERT PRODUCT
            client
                .from("products")
                .insert(productData)

            println("PRODUCT INSERT SUCCESS")

        } catch (e: Exception) {

            e.printStackTrace()

            throw Exception(
                e.message ?: "Unknown Error"
            )
        }
    }


    override suspend fun acceptorder(
        productId: String,
        productInfo: ProductInfo
    ) {

        try {

            println("PRODUCT ID = $productId")
            println("STATUS = ${productInfo.status}")

            val response = client
                .from("products")
                .update(
                    {
                        set(
                            "status",
                            productInfo.status ?: "Pending"
                        )
                    }
                ) {

                    select()

                    filter {

                        eq(
                            "product_id",
                            productId
                        )
                    }
                }

            println("UPDATE RESPONSE = $response")

        } catch (e: Exception) {

            e.printStackTrace()

            throw Exception(
                e.message ?: "Unknown Error"
            )
        }
    }


    override suspend fun updateProduct(
        productId: String, productInfo: ProductInfo
    ) {

        try {

            // CURRENT USER
            val currentUser =
                client.auth.currentUserOrNull()
                    ?: throw Exception("User not logged in")

            val userId = currentUser.id

            // GET SHOP DATA
            val userdata =
                client
                    .from("users")
                    .select {

                        filter {

                            eq("user_id", userId)
                        }
                    }
                    .decodeSingleOrNull<Userinfo>()

            // SHOP NOT FOUND
            if (userdata == null) {

                throw Exception("Users not found")
            }

            // UPDATE PRODUCT
            client
                .from("products")
                .update(

                    {

                        // ADD TO CART
                        set(
                            "add_to_cart",
                            productInfo.add_to_cart
                        )

                        // USER INFO
                        set(
                            "user_id",
                            userId
                        )

                        set(
                            "user_name",
                            productInfo.user_name
                        )

                        set(
                            "user_phone",
                            productInfo.user_phone
                        )

                        set(
                            "user_address",
                            productInfo.user_address
                        )

                        // CREATED TIME
                        set(
                            "created_at",
                            System.currentTimeMillis()
                        )
                    }

                ) {

                    filter {

                        eq(
                            "product_id",
                            productId
                        )
                    }
                }

            println("PRODUCT UPDATE SUCCESS")

        } catch (e: Exception) {

            e.printStackTrace()

            throw Exception(
                e.message ?: "Unknown Error"
            )
        }
    }

    override suspend fun getAllProducts(): List<ProductInfo> {

        return try {

            client
                .from("products")
                .select()
                .decodeList<ProductInfo>()

        } catch (e: Exception) {

            e.printStackTrace()

            emptyList()
        }
    }
    override suspend fun getAllByProducts(): List<ProductInfo> {

        return try {

            // 🔥 Current logged user
            val currentUser =
                client.auth.currentUserOrNull()
                    ?: throw Exception("User not logged in")

            val userId = currentUser.id

            println("CURRENT USER ID = $userId")

            // 🔥 Get only logged user's products
            client
                .from("products")
                .select {
                    filter {
                        eq("user_id", userId)
                    }
                }
                .decodeList<ProductInfo>()

        } catch (e: Exception) {

            e.printStackTrace()

            emptyList()
        }
    }
    override suspend fun getAllaccpetProducts(): List<ProductInfo> {

        return try {

            client
                .from("products")
                .select {

                    filter {

                        eq(
                            "add_to_cart",
                            true
                        )
                    }
                }
                .decodeList<ProductInfo>()

        } catch (e: Exception) {

            e.printStackTrace()

            emptyList()
        }
    }


    override suspend fun Shoplogout() {
        client.auth.signOut()
    }
}