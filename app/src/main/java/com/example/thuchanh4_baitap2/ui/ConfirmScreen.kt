package com.example.thuchanh4_baitap2.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun ConfirmScreen(navController: NavHostController, email: String, code: String, password: String) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Confirm Information", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Email: $email")
        Text("Code: $code")
        Text("Password: $password")
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                // Quay về màn hình đầu tiên và xóa stack cũ
                navController.navigate("forget") {
                    popUpTo("forget") { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }
    }
}