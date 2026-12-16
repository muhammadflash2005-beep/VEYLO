package com.veylo.controller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { VeyloHome() } }
    }
}

@Composable
private fun VeyloHome() {
    var address by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Not connected") }
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("VEYLO", style = MaterialTheme.typography.headlineLarge)
            Text("Secure remote access. Your devices, your permission.")
            Card(shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Connect to a Windows host", style = MaterialTheme.typography.titleMedium)
                    OutlinedTextField(
                        value = address, onValueChange = { address = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Host code or address") },
                        singleLine = true
                    )
                    Button(onClick = { status = if (address.isBlank()) "Enter a host code or address." else "Pairing is not available yet. Host identity and approval are being implemented." }, modifier = Modifier.fillMaxWidth()) {
                        Text("Request connection")
                    }
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Connection status")
                Text(status, color = MaterialTheme.colorScheme.secondary)
            }
            Spacer(Modifier.height(8.dp))
            Text("Milestone 1 · Application foundation", style = MaterialTheme.typography.labelLarge)
            Text("No remote-control session can start until device identity, pairing and host approval are implemented.")
        }
    }
}
