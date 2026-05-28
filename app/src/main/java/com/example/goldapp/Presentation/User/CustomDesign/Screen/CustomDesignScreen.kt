package com.example.goldapp.Presentation.User.CustomDesign.Screen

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.rounded.Iron
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.goldapp.Domain.Model.UserCustomDesign
import com.example.goldapp.Presentation.Navigation.Routes
import com.example.goldapp.Presentation.User.CustomDesign.ViewModel.CustomDesignViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CustomDesignScreen(
    viewModel: CustomDesignViewModel = koinViewModel(),
    navController: NavController
) {

    val state = viewModel.customDesignState.collectAsStateWithLifecycle()

    val context = LocalContext.current

    LaunchedEffect(key1 = state.value.success) {
        state.value.success?.let {
            navController.navigate(Routes.OrderSucess) {
                popUpTo(Routes.OrderSucess) { inclusive = true }
            }
        }
    }

    LaunchedEffect(key1 = state.value.error) {
        state.value.error?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Custom Design",
                            fontWeight = FontWeight.Bold,
                            fontSize = 23.sp,
                            color = Color.Black
                        )
                        Text(
                            "Submit your jewellery design request",
                            color = Color.Gray,
                            fontSize = 16.sp
                        )
                    }
                }
            )
        }
    ) { innerpadding ->


        var imageUri by remember { mutableStateOf<Uri?>(null) }
        var metal by remember { mutableStateOf("") }
        var gram by remember { mutableStateOf("") }
        var carat by remember { mutableStateOf("") }
        var description by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerpadding),
        ) {
            JewelCardTextField(
                value = metal,
                onValueChange = { metal = it },
                label = "METAL NAME",
                placeholder = "Enter your metal name",
                leadingIcon = Icons.Filled.DesignServices,
                modifier = Modifier,
                keyboardType = KeyboardType.Text,
                singleLine = true,
                maxLines = 1
            )
            JewelCardTextField(
                value = gram,
                onValueChange = { gram = it },
                label = "GRAM",
                placeholder = "Enter gram",
                leadingIcon = Icons.Filled.MonitorWeight,
                modifier = Modifier,
                keyboardType = KeyboardType.Number,
                singleLine = true,
                maxLines = 1
            )
            JewelCardTextField(
                value = carat,
                onValueChange = { carat = it },
                label = "CARAT",
                placeholder = "Enter Carat",
                leadingIcon = Icons.Filled.Public,
                modifier = Modifier,
                keyboardType = KeyboardType.Number,
                singleLine = true,
                maxLines = 1
            )

            JewelCardTextField(
                value = description,
                onValueChange = { description = it },
                label = "DESCRIPTION",
                placeholder = "Enter Description",
                leadingIcon = Icons.Filled.Description,
                modifier = Modifier,
                keyboardType = KeyboardType.Text,
                singleLine = false,
                maxLines = 3
            )
            JewelImageUploadCard(
                imageUri = imageUri,
                onImageSelected = { imageUri = it }
            )

            Button(
                onClick = {
                    if (imageUri == null) {
                        Toast.makeText(context, "Select image", Toast.LENGTH_SHORT).show()
                        return@Button
                    }


                    val design = UserCustomDesign(
                        user_id = "",
                        metal = metal,
                        gram = gram.toDoubleOrNull() ?: 0.0,
                        carat = carat.toIntOrNull() ?: 0,
                        image_url = imageUri.toString(), // handled in repo
                        description = description
                    )

                    viewModel.insertDesign( design ,context)

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBBAD06))
            ) {
                Text(
                    text = "SUBMIT DESIGN ",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
            }

        }
    }
    if (state.value.loading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.6f)),
            contentAlignment = Alignment.Center
        ) {
            LoadingIndicator()
        }
    }


}


@Composable
fun JewelCardTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    leadingIcon: ImageVector,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    maxLines: Int = 1,
) {
    var isFocused by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(10.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Black),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column {
            // ── Card Header Row ───────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Gold circular icon
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFC9B60B)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = leadingIcon,
                        contentDescription = label,
                        tint = Color.Black,
                        modifier = Modifier.size(18.dp)
                    )
                }

                // Label
                Text(
                    text = label,
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // ── Input Field ───────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, bottom = 14.dp)
            ) {
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = singleLine,
                    maxLines = maxLines,
                    keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                    textStyle = TextStyle(
                        color = Color.White,
                        fontSize = 14.sp
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF333333))
                        .then(
                            if (isFocused)
                                Modifier.border(1.dp, Color(0xFFE0CB0D), RoundedCornerShape(8.dp))
                            else
                                Modifier
                        )
                        .padding(horizontal = 12.dp, vertical = 11.dp)
                        .onFocusChanged { isFocused = it.isFocused },
                    decorationBox = { innerTextField ->
                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                color = Color(0xFF666666),
                                fontSize = 14.sp
                            )
                        }
                        innerTextField()
                    }
                )
            }
        }
    }
}

@Composable
fun JewelImageUploadCard(
    imageUri: Uri?,
    onImageSelected: (Uri?) -> Unit,
    modifier: Modifier = Modifier
) {
    // Image picker launcher
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { onImageSelected(it) }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(10.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Black),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column {

            // ── Card Header Row ───────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Gold circular icon
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE0CB0D)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Image,
                        contentDescription = "Image Upload",
                        tint = Color.Black,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Text(
                    text = "Reference Image",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // ── Upload Area ───────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, bottom = 14.dp)
            ) {
                if (imageUri == null) {
                    // ── Empty State: Tap to Upload ────────────
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFF333333))
                            .border(
                                width = 1.5.dp,
                                color = Color(0xFFE0CB0D),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clickable { launcher.launch("image/*") }
                            .padding(vertical = 24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            // Upload Icon Circle
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFE0CB0D)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Image,
                                    contentDescription = "Upload",
                                    tint = Color.Black,
                                    modifier = Modifier.size(24.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "Tap to Upload Image",
                                color = Color(0xFFE0CB0D),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )

                            Text(
                                text = "PNG, JPG, WEBP supported",
                                color = Color(0xFF666666),
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                } else {
                    // ── Preview State: Show selected image ────
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .border(
                                width = 1.5.dp,
                                color = Color(0xFFE0CB0D),
                                shape = RoundedCornerShape(8.dp)
                            )
                    ) {
                        // Selected image preview
                        AsyncImage(
                            model = imageUri,
                            contentDescription = "Selected Image",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )

                        // Remove (X) button - top right
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(6.dp)
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.7f))
                                .clickable { onImageSelected(null) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Remove Image",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }

                        // Change image label - bottom
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .background(Color.Black.copy(alpha = 0.55f))
                                .clickable { launcher.launch("image/*") }
                                .padding(vertical = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Tap to change image",
                                color = Color(0xFFE0CB0D),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}