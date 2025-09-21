package com.example.tvchannels

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.focusable
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.tv.material3.Card
import androidx.tv.material3.CardDefaults
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import androidx.tv.material3.Text
import kotlinx.coroutines.delay
import com.example.tvchannels.data.Channel
import com.example.tvchannels.data.ChannelRepository
import com.example.tvchannels.ui.components.RemoteChannelInput
import com.example.tvchannels.ui.components.YouTubePlayerView
import com.example.tvchannels.ui.screens.WelcomeScreen
import com.example.tvchannels.ui.theme.TVChannelsTheme
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TVChannelsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape
                ) {
                    TVChannelsApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun TVChannelsApp() {
    var showWelcome by remember { mutableStateOf(true) }
    var currentChannel by remember { mutableStateOf<Channel?>(null) }
    var currentPlayer by remember { mutableStateOf<YouTubePlayer?>(null) }
    var inputText by remember { mutableStateOf("") }
    var showInputOverlay by remember { mutableStateOf(false) }
    var showChannelTable by remember { mutableStateOf(false) }

    if (showWelcome) {
        WelcomeScreen(
            currentChannel = currentChannel,
            onNavigateToMain = { showWelcome = false }
        )
        return
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Full Screen YouTube Player
        if (currentChannel != null && !showChannelTable) {
            YouTubePlayerView(
                videoId = currentChannel!!.youtubeVideoId,
                modifier = Modifier.fillMaxSize(),
                onPlayerReady = { player ->
                    currentPlayer = player
                }
            )
        } else {
            Surface(
                modifier = Modifier.fillMaxSize()
            ) {
                ChannelTable()
            }
        }

        // Tiny Input Overlay (Top Right) - Only shows during input
        if (showInputOverlay && inputText.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(24.dp)
                    .size(80.dp, 50.dp),
                colors = CardDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f)
                ),
                onClick = { /* Tiny overlay */ }
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "CH $inputText",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        // Hidden Remote Input Handler
        RemoteChannelInput(
            currentChannel = currentChannel,
            onChannelChange = { channelNumber ->
                val channel = ChannelRepository.getChannel(channelNumber)
                if (channel != null) {
                    currentChannel = channel
                    showChannelTable = false
                    // Load new video in existing player if available
                    currentPlayer?.loadVideo(channel.youtubeVideoId, 0f)
                }
            },
            onInputChange = { input ->
                inputText = input
                showInputOverlay = input.isNotEmpty()
            },
            onBackPressed = {
                if (currentChannel != null && !showChannelTable) {
                    // If video is playing, go back to channel table
                    showChannelTable = true
                } else if (showChannelTable) {
                    // If on channel table, exit app
                    android.os.Process.killProcess(android.os.Process.myPid())
                }
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun ChannelTable() {
    val channels = ChannelRepository.getAllChannels()
    val listState = rememberLazyListState()
    val focusRequester = remember { FocusRequester() }
    val coroutineScope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .focusRequester(focusRequester)
            .focusable()
            .onKeyEvent { keyEvent ->
                if (keyEvent.type == KeyEventType.KeyDown) {
                    when (keyEvent.key) {
                        Key.DirectionUp -> {
                            if (listState.firstVisibleItemIndex > 0) {
                                coroutineScope.launch {
                                    listState.animateScrollToItem(listState.firstVisibleItemIndex - 1)
                                }
                            }
                            true
                        }
                        Key.DirectionDown -> {
                            if (listState.firstVisibleItemIndex < channels.size - 1) {
                                coroutineScope.launch {
                                    listState.animateScrollToItem(listState.firstVisibleItemIndex + 1)
                                }
                            }
                            true
                        }
                        else -> false
                    }
                } else {
                    false
                }
            }
    ) {
        Text(
            text = "Available Channels",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        // Table Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Channel",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(0.3f)
            )
            Text(
                text = "Channel Name",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(0.7f)
            )
        }
        
        // Scrollable Channel List
        LazyColumn(
            state = listState,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(channels) { channel ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "CH ${channel.number}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(0.3f)
                    )
                    Text(
                        text = channel.name,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(0.7f)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TVChannelsAppPreview() {
    TVChannelsTheme {
        TVChannelsApp()
    }
}