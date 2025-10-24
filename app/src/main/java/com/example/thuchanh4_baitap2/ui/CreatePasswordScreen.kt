package com.example.thuchanh4_baitap2.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun CreatePasswordScreen(navController: NavController, email: String, code: String) {
    var password by remember { mutableStateOf("") }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Create New Password", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("New Password") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (password.isNotEmpty()) {
                navController.navigate("confirm/$email/$code/$password")
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Next")
        }
    }
}