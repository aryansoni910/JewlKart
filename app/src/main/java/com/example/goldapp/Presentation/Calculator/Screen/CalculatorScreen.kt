package com.example.goldapp.Presentation.Calculator.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.goldapp.Presentation.User.Rates.ViewModel.RatesViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(navController: NavController) {

    var input by remember {
        mutableStateOf("0")
    }

    val buttons = listOf(
        "C", "+/-", "%", "÷",
        "7", "8", "9", "×",
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "="
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Calculator", fontSize = 24.sp,
                            color = Color(0xFFE7B009)
                        )
                    }
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = null,
                        tint = Color(0xFFD4AF37),
                        modifier = Modifier
                            .size(30.dp)
                            .clickable {
                                navController.popBackStack()
                            }
                    )
                }, actions = {
                    Icon(
                        imageVector = Icons.Default.Calculate,
                        contentDescription = null,
                        tint = Color(0xFFD4AF37),
                        modifier = Modifier.size(30.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                )
            )
        }
    ) { innerpadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(16.dp)
                .padding(innerpadding)
        ) {


            Spacer(modifier = Modifier.height(20.dp))

            DisplaySection(input)

            Spacer(modifier = Modifier.height(18.dp))

            RatesSection(
                onRateClick = { rate ->

                    input =
                        if (input == "0") {

                            rate

                        } else {

                            "$input×$rate"
                        }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            CalculatorButtons(
                buttons = buttons,
                onClick = {
                    input = HandleCalculator(input, it)
                }
            )
        }
    }
}


@Composable
fun CalculatorButtons(
    buttons: List<String>,
    onClick: (String) -> Unit
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.height(500.dp)
    ) {

        items(buttons.size) { index ->

            val button = buttons[index]

            CalculatorButton(
                text = button,
                onClick = {
                    onClick(button)
                }
            )
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    onClick: () -> Unit
) {

    val isOperator = listOf(
        "÷", "×", "-", "+", "="
    ).contains(text)

    Box(
        modifier = Modifier
            .height(95.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                if (isOperator)
                    Color(0xFFD4AF37)
                else
                    Color(0xFF1E1E1E)
            )
            .clickable {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = text,
            fontSize = 34.sp,
            color = if (isOperator)
                Color.Black
            else
                Color.White
        )
    }
}

@Composable
fun DisplaySection(input: String) {

    Column {

        Text(
            text = "GOLD & SILVER CALCULATOR",
            color = Color.Gray,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF161616))
                .padding(20.dp),
            contentAlignment = Alignment.BottomEnd
        ) {

            Text(
                text = input,
                color = Color.White,
                fontSize = 42.sp,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.horizontalScroll(
                    rememberScrollState()
                )
            )
        }
    }
}

@Composable
fun RateCard(
    title: String,
    price: String,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFF1E1E1E))
            .border(
                1.dp,
                Color(0xFF5A4A00),
                RoundedCornerShape(18.dp)
            )
            .clickable {
                onClick()
            }
            .padding(
                horizontal = 18.dp,
                vertical = 14.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = title,
            color = Color(0xFFD4AF37),
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = price,
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun RatesSection(
    onRateClick: (String) -> Unit,
    viewModel: RatesViewModel = koinViewModel()
) {

    val state = viewModel.ratesState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.fetchRates()
    }
    if (state.value.isLoading) {
        Box(modifier = Modifier.fillMaxSize()) {
            LoadingIndicator()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Color(0xFF161616))
            .padding(16.dp)
    ) {

        Text(
            text = "LIVE RATES (PER GRAM)",
            color = Color.Gray,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.horizontalScroll(
                rememberScrollState()
            )
        ) {

            state.value.goldPrice?.let {

                RateCard(
                    title = "24K Gold",
                    price = "₹%.2f".format(it),
                    onClick = {
                        onRateClick(it.toString())
                    }
                )
            }

            state.value.gold22K?.let {

                RateCard(
                    title = "22K Gold",
                    price = "₹%.2f".format(it),
                    onClick = {
                        onRateClick(it.toString())
                    }
                )
            }

            state.value.gold18K?.let {

                RateCard(
                    title = "18K Gold",
                    price = "₹%.2f".format(it),
                    onClick = {
                        onRateClick(it.toString())
                    }
                )
            }

            state.value.silverPrice?.let {

                RateCard(
                    title = "Silver",
                    price = "₹%.2f".format(it),
                    onClick = {
                        onRateClick(it.toString())
                    }
                )
            }
        }
    }
}

fun HandleCalculator(
    current: String,
    button: String
): String {

    return when (button) {

        "C" -> "0"

        "=" -> {

            try {

                val expression = current
                    .replace("×", "*")
                    .replace("÷", "/")

                val result = calculateExpression(expression)

                if (result % 1 == 0.0) {
                    result.toInt().toString()
                } else {
                    result.toString()
                }

            } catch (e: Exception) {
                "Error"
            }
        }

        "+/-" -> {
            if (current.startsWith("-")) {
                current.removePrefix("-")
            } else {
                "-$current"
            }
        }

        else -> {

            if (current == "0") {
                button
            } else {
                current + button
            }
        }
    }
}


fun calculateExpression(expression: String): Double {

    try {

        var exp = expression

        // Handle percentage
        exp = exp.replace("%", "/100")

        // Split numbers/operators safely
        val numbers = mutableListOf<Double>()
        val operators = mutableListOf<Char>()

        var current = ""

        exp.forEachIndexed { index, char ->

            if (
                char == '+' ||
                char == '-' ||
                char == '*' ||
                char == '/'
            ) {

                // Ignore negative sign at first position
                if (char == '-' && index == 0) {
                    current += char
                } else {

                    if (current.isNotEmpty()) {
                        numbers.add(current.toDouble())
                    }

                    operators.add(char)
                    current = ""
                }

            } else {

                current += char
            }
        }

        if (current.isNotEmpty()) {
            numbers.add(current.toDouble())
        }

        if (numbers.isEmpty()) return 0.0

        var result = numbers[0]

        for (i in operators.indices) {

            if (i + 1 >= numbers.size) break

            result = when (operators[i]) {

                '+' -> result + numbers[i + 1]

                '-' -> result - numbers[i + 1]

                '*' -> result * numbers[i + 1]

                '/' -> result / numbers[i + 1]

                else -> result
            }
        }

        return result

    } catch (e: Exception) {

        e.printStackTrace()
        return 0.0
    }
}