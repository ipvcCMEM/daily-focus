package com.example.dailyfocus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun FocusScreen(navController: NavController) {

    var timeLeft by remember { mutableStateOf(1500) }

    LaunchedEffect(Unit) {

        while (timeLeft > 0) {
            delay(1000)
            timeLeft--
        }

    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "$timeLeft",
            fontSize = 40.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {

            navController.popBackStack()

        }) {
            Text("Stop Session")
        }

    }
}