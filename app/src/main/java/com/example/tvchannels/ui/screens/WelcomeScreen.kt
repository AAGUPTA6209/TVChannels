package com.example.tvchannels.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import androidx.tv.material3.Text
import com.example.tvchannels.data.Channel
import kotlinx.coroutines.delay

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun WelcomeScreen(
    currentChannel: Channel?,
    onNavigateToMain: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showWelcome by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(3000) // Show welcome screen for 3 seconds
        showWelcome = false
        onNavigateToMain()
    }

    Surface(
        modifier = modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "TV Channels",
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(24.dp))
                
                Text(
                    text = "Traditional Channel Numbers\nfor YouTube Videos",
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center
                )
                
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(24.dp))
                
                // Current Channel Info
                if (currentChannel != null) {
                    Text(
                        text = "Current Channel:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "CH ${currentChannel.number} - ${currentChannel.name}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    if (currentChannel.description.isNotEmpty()) {
                        Text(
                            text = currentChannel.description,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    Text(
                        text = "No channel selected",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(24.dp))
                
                Text(
                    text = "Loading...",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

