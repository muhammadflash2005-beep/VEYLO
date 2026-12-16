package com.veylo.controller

import android.content.Intent
import android.net.Uri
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

private val CURRENT_VERSION = BuildConfig.VERSION_NAME
private const val RELEASE_API = "https://api.github.com/repos/muhammadflash2005-beep/VEYLO/releases/latest"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { VeyloHome(onOpenRelease = { url ->
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }) } }
    }
}

@Composable
private fun VeyloHome(onOpenRelease: (String) -> Unit) {
    val context = LocalContext.current
    var deviceId by remember { mutableStateOf("Generating secure device identity…") }
    var address by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Not connected") }
    var updateStatus by remember { mutableStateOf("Updates have not been checked yet.") }
    var releaseUrl by remember { mutableStateOf<String?>(null) }
    var latestVersion by remember { mutableStateOf<String?>(null) }
    var checking by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) {
        deviceId = withContext(Dispatchers.IO) {
            runCatching { DeviceIdentity.getOrCreate(context).deviceId }.getOrElse { "Identity unavailable: ${it.message ?: "unknown error"}" }
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("VEYLO", style = MaterialTheme.typography.headlineLarge)
            Text("Secure remote access. Your devices, your permission.")
            Card(shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("This device", style = MaterialTheme.typography.titleMedium)
                    Text("Secure device ID", style = MaterialTheme.typography.labelMedium)
                    Text(deviceId, style = MaterialTheme.typography.bodySmall)
                    Text("The private key is generated and kept inside Android Keystore. It is not uploaded or shared.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                }
            }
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
            Card(shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Auto Updates", style = MaterialTheme.typography.titleMedium)
                    Text("Installed version: $CURRENT_VERSION")
                    Text(updateStatus, color = MaterialTheme.colorScheme.secondary)
                    Button(
                        enabled = !checking,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            checking = true
                            updateStatus = "Checking GitHub Releases…"
                            scope.launch {
                                val result = withContext(Dispatchers.IO) { checkLatestRelease() }
                                latestVersion = result?.first
                                releaseUrl = result?.second
                                updateStatus = when {
                                    result == null -> "Could not check for updates. Check your internet connection and try again."
                                    isNewerVersion(result.first, CURRENT_VERSION) -> "VEYLO ${result.first} is available."
                                    else -> "You're up to date."
                                }
                                checking = false
                            }
                        }
                    ) { Text(if (checking) "Checking…" else "Check for updates") }
                    if (latestVersion != null && releaseUrl != null && isNewerVersion(latestVersion!!, CURRENT_VERSION)) {
                        Button(onClick = { onOpenRelease(releaseUrl!!) }, modifier = Modifier.fillMaxWidth()) {
                            Text("View update download")
                        }
                    }
                    Text("Updates are checked against the public VEYLO GitHub Releases page. Installation is user-confirmed.")
                }
            }
            Spacer(Modifier.height(4.dp))
            Text("Milestone 1 · Application foundation", style = MaterialTheme.typography.labelLarge)
            Text("Pairing, identity, remote viewing and control are still under implementation.")
        }
    }
}

private fun checkLatestRelease(): Pair<String, String>? {
    val connection = (URL(RELEASE_API).openConnection() as HttpURLConnection).apply {
        requestMethod = "GET"
        connectTimeout = 8000
        readTimeout = 8000
        setRequestProperty("Accept", "application/vnd.github+json")
        setRequestProperty("X-GitHub-Api-Version", "2022-11-28")
    }
    return try {
        if (connection.responseCode !in 200..299) return null
        val json = JSONObject(connection.inputStream.bufferedReader().use { it.readText() })
        val version = json.optString("tag_name").removePrefix("v").takeIf { it.isNotBlank() } ?: return null
        val url = json.optString("html_url").takeIf { it.startsWith("https://github.com/") } ?: return null
        version to url
    } finally {
        connection.disconnect()
    }
}

private fun isNewerVersion(candidate: String, installed: String): Boolean {
    fun parts(value: String) = value.split(".").map { it.toIntOrNull() ?: 0 }
    val a = parts(candidate)
    val b = parts(installed)
    for (i in 0 until maxOf(a.size, b.size)) {
        val left = a.getOrElse(i) { 0 }
        val right = b.getOrElse(i) { 0 }
        if (left != right) return left > right
    }
    return false
}
