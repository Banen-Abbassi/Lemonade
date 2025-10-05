package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                LemonApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonApp() {
    var currentStep by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Lemonade")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFFEB3B) // Yellow
                )
            )


        }
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = MaterialTheme.colorScheme.background
        ) {
            when (currentStep) {
                1 -> {
                    LemonStep(
                        text = stringResource(R.string.select),
                        imageRes = R.drawable.lemon_tree,
                        contentDescription = stringResource(R.string.lemon_tree)
                    ) {
                        currentStep = 2
                        squeezeCount = Random.nextInt(2, 5)
                    }
                }
                2 -> {
                    LemonStep(
                        text = stringResource(R.string.squeeze),
                        imageRes = R.drawable.lemon_squeeze,
                        contentDescription = stringResource(R.string.Lemon)
                    ) {
                        squeezeCount--
                        if (squeezeCount == 0) {
                            currentStep = 3
                        }
                    }
                }
                3 -> {
                    LemonStep(
                        text = stringResource(R.string.drink),
                        imageRes = R.drawable.lemon_drink,
                        contentDescription = stringResource(R.string.glass_lemonade)
                    ) {
                        currentStep = 4
                    }
                }
                4 -> {
                    LemonStep(
                        text = stringResource(R.string.start_again),
                        imageRes = R.drawable.lemon_restart,
                        contentDescription = stringResource(R.string.empty_glass)
                    ) {
                        currentStep = 1
                    }
                }
            }
        }
    }
}


@Composable
fun LemonStep(
    text: String,
    imageRes: Int,
    contentDescription: String,
    onImageClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .background(
                    color = Color(0xFFB2DFDB), // Pastel green
                    shape = RoundedCornerShape(8.dp)
                )
                .clickable(onClick = onImageClick),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(imageRes),
                contentDescription = contentDescription,
                modifier = Modifier.size(150.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = text,
            fontSize = 18.sp
        )
    }
}



@Preview(showBackground = true)
@Composable
fun LemonadePreview() {
    LemonadeTheme {
        LemonApp()
    }
}
