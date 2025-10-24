package com.example.thuchanh4_baitap2.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
@Composable
fun VerifyCodeScreen(navController: NavController, email: String) {
    var code by remember { mutableStateOf("") }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Verify Code", style = MaterialTheme.typography.titleLarge)
        Text("Email: $email")
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = code,
            onValueChange = { code = it },
            label = { Text("Enter code") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (code.isNotEmpty()) {
                navController.navigate("create/$email/$code")
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Next")
        }
    }
}