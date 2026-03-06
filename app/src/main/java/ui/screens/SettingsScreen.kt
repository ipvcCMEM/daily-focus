package com.example.dailyfocus.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun SettingsScreen(navController: NavController) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Text("Timer Duration")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { }) {
            Text("15 minutes")
        }

        Button(onClick = { }) {
            Text("25 minutes")
        }

        Button(onClick = { }) {
            Text("45 minutes")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {

            navController.popBackStack()

        }) {
            Text("Back")
        }

    }
}