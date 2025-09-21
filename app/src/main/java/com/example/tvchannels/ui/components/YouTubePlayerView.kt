package com.example.tvchannels.ui.components

import android.content.Context
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

@Composable
fun YouTubePlayerView(
    videoId: String,
    modifier: Modifier = Modifier,
    onPlayerReady: (YouTubePlayer) -> Unit = {},
    onPlayerStateChange: (String) -> Unit = {}
) {
    val context = LocalContext.current
    var playerView by remember { mutableStateOf<YouTubePlayerView?>(null) }

    AndroidView(
        factory = { ctx ->
            YouTubePlayerView(ctx).apply {
                playerView = this
                addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                    override fun onReady(youTubePlayer: YouTubePlayer) {
                        onPlayerReady(youTubePlayer)
                        youTubePlayer.loadVideo(videoId, 0f)
                    }

                })
            }
        },
        modifier = modifier.fillMaxSize(),
        update = { view ->
            // Update the video if needed
        }
    )

    DisposableEffect(Unit) {
        onDispose {
            playerView?.release()
        }
    }
}

