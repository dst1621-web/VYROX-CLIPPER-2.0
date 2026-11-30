
package com.vyrox.clipper

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                VyroxHome()
            }
        }
    }
}

@Composable
fun VyroxHome() {

    var videoUrl by remember { mutableStateOf("") }
    var selectedVideo by remember { mutableStateOf<Uri?>(null) }
    var selectedMode by remember { mutableStateOf("Streamer") }
    var message by remember { mutableStateOf("Ready to create clips") }

    val videoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedVideo = uri
            message = "Video selected successfully"
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Text(
                text = "VYROX",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "CLIPPER 2.0",
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "AI VIDEO CLIPPING STUDIO",
                style = MaterialTheme.typography.labelMedium
            )

            HorizontalDivider()

            Text(
                text = "Paste YouTube Video Link",
                style = MaterialTheme.typography.titleMedium
            )

            OutlinedTextField(
                value = videoUrl,
                onValueChange = { videoUrl = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Paste your video URL here")
                },
                singleLine = true
            )

            Text(
                text = "YouTube import requires an authorized video source.",
                style = MaterialTheme.typography.bodySmall
            )

            Button(
                onClick = {
                    message = if (
                        videoUrl.contains("youtube.com") ||
                        videoUrl.contains("youtu.be")
                    ) {
                        "Link received. Authorized video import is not connected yet."
                    } else {
                        "Please enter a valid YouTube link."
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Check YouTube Link")
            }

            HorizontalDivider()

            Text(
                text = "Or Upload MP4 Video",
                style = MaterialTheme.typography.titleMedium
            )

            OutlinedButton(
                onClick = {
                    videoPicker.launch(arrayOf("video/*"))
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Select Video From Phone")
            }

            Text(
                text = selectedVideo?.lastPathSegment
                    ?: "No video selected",
                style = MaterialTheme.typography.bodySmall
            )

            HorizontalDivider()

            Text(
                text = "Choose Clipping Mode",
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilterChip(
                    selected = selectedMode == "Streamer",
                    onClick = { selectedMode = "Streamer" },
                    label = { Text("Streamer") }
                )

                FilterChip(
                    selected = selectedMode == "Podcast",
                    onClick = { selectedMode = "Podcast" },
                    label = { Text("Podcast") }
                )
            }

            Button(
                onClick = {
                    message = if (selectedVideo != null) {
                        "$selectedMode mode selected. AI processing will be added next."
                    } else {
                        "Please select a video first."
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Analyze Video")
            }

            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )

            HorizontalDivider()

            Text(
                text = "VYROX CLIPPER 2.0",
                style = MaterialTheme.typography.labelSmall
            )

            Text(
                text = "Powered by Free Offline AI",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
