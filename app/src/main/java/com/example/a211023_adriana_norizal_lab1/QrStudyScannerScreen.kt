package com.example.a211023_adriana_norizal_lab1

import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp

@Composable
fun QrStudyScannerScreen(onBack: () -> Unit) {
    var capturedImage by remember { mutableStateOf<Bitmap?>(null) }
    var message by remember { mutableStateOf("Use the device camera to capture a study QR code or learning material.") }

    // Uses the phone's camera through the Android camera app.
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            capturedImage = bitmap
            message = "Image captured successfully. Camera sensor is working."
        } else {
            message = "No image captured. Please try again."
        }
    }

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Study Camera", style = MaterialTheme.typography.headlineMedium)
        Text("Use your phone camera to capture a study resource or learning material.")
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { cameraLauncher.launch(null) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Capture Study Image") }
        Text(message, style = MaterialTheme.typography.bodyMedium)
        capturedImage?.let { bitmap ->
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = "Captured study image",
                modifier = Modifier.fillMaxWidth().weight(1f)
            )
        } ?: Spacer(Modifier.weight(1f))
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Back") }
    }
}
