package com.example.tvchannels.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Button
import androidx.tv.material3.ButtonDefaults
import androidx.tv.material3.Card
import androidx.tv.material3.CardDefaults
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import com.example.tvchannels.data.Channel
import com.example.tvchannels.data.ChannelRepository

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun ChannelNumberInput(
    currentChannel: Channel?,
    onChannelChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var inputText by remember { mutableStateOf("") }
    var showInput by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Current Channel Display
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.colors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ),
            onClick = { /* Channel display */ }
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Current Channel",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = currentChannel?.let { "CH ${it.number}" } ?: "No Channel",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = currentChannel?.name ?: "",
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (currentChannel?.description?.isNotEmpty() == true) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = currentChannel.description,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Channel Number Input
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Enter Channel Number:",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(end = 16.dp)
            )
            
            Card(
                modifier = Modifier
                    .width(120.dp)
                    .height(60.dp),
                colors = CardDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                onClick = { /* Focus handling */ }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            if (showInput) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surface
                        )
                        .border(
                            width = 2.dp,
                            color = if (showInput) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .focusRequester(focusRequester)
                        .focusable(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (showInput) inputText else "CH",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (showInput) MaterialTheme.colorScheme.onPrimaryContainer
                        else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Number Pad
        val numbers = listOf(
            listOf(1, 2, 3),
            listOf(4, 5, 6),
            listOf(7, 8, 9),
            listOf(0)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            numbers.forEach { row ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { number ->
                        Button(
                            onClick = {
                                if (number == 0 && inputText.isEmpty()) return@Button
                                inputText += number.toString()
                                showInput = true
                                
                                // Auto-submit after 2 digits
                                if (inputText.length >= 2) {
                                    val channelNumber = inputText.toIntOrNull()
                                    if (channelNumber != null) {
                                        onChannelChange(channelNumber)
                                        inputText = ""
                                        showInput = false
                                    }
                                }
                            },
                            modifier = Modifier.size(60.dp),
                            colors = ButtonDefaults.colors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text(
                                text = number.toString(),
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Control Buttons
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    if (inputText.isNotEmpty()) {
                        inputText = inputText.dropLast(1)
                        if (inputText.isEmpty()) {
                            showInput = false
                        }
                    }
                },
                colors = ButtonDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Clear")
            }

            Button(
                onClick = {
                    val channelNumber = inputText.toIntOrNull()
                    if (channelNumber != null) {
                        onChannelChange(channelNumber)
                        inputText = ""
                        showInput = false
                    }
                },
                colors = ButtonDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.secondary
                )
            ) {
                Text("Go")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Channel Navigation
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    currentChannel?.let { channel ->
                        val prevChannel = ChannelRepository.getChannel(channel.number - 1)
                        if (prevChannel != null) {
                            onChannelChange(prevChannel.number)
                        }
                    }
                },
                enabled = currentChannel?.let { ChannelRepository.getChannel(it.number - 1) != null } ?: false
            ) {
                Text("Previous")
            }

            Button(
                onClick = {
                    currentChannel?.let { channel ->
                        val nextChannel = ChannelRepository.getChannel(channel.number + 1)
                        if (nextChannel != null) {
                            onChannelChange(nextChannel.number)
                        }
                    }
                },
                enabled = currentChannel?.let { ChannelRepository.getChannel(it.number + 1) != null } ?: false
            ) {
                Text("Next")
            }
        }
    }
}

