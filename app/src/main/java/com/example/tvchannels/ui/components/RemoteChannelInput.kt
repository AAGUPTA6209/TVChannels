package com.example.tvchannels.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.ui.Modifier
import androidx.compose.foundation.focusable
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import com.example.tvchannels.data.Channel
import com.example.tvchannels.data.ChannelRepository

@Composable
fun RemoteChannelInput(
    currentChannel: Channel?,
    onChannelChange: (Int) -> Unit,
    onInputChange: (String) -> Unit = {},
    onBackPressed: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var inputText by remember { mutableStateOf("") }
    var showInput by remember { mutableStateOf(false) }
    var triggerDelay by remember { mutableStateOf(false) }
    var delayInput by remember { mutableStateOf("") }
    var hideOverlayTimer by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }
    val coroutineScope = rememberCoroutineScope()

    // Handle hiding overlay after timeout
    LaunchedEffect(inputText) {
        if (inputText.isNotEmpty()) {
            hideOverlayTimer = false
            delay(5000) // Hide overlay after 5 seconds of no input
            if (!triggerDelay) {
                onInputChange("")
            }
        }
    }

    // Handle 3-second delay for channel switching
    LaunchedEffect(triggerDelay) {
        if (triggerDelay) {
            delay(3000) // 3-second delay
            val channelNumber = delayInput.toIntOrNull()
            if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                onChannelChange(channelNumber)
                inputText = ""
                showInput = false
                onInputChange("") // This will hide the overlay
            }
            triggerDelay = false
            delayInput = ""
        }
    }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    // Invisible key event handler - no visible UI
    androidx.compose.foundation.layout.Box(
        modifier = modifier
            .fillMaxSize()
            .focusRequester(focusRequester)
            .focusable()
            .onKeyEvent { keyEvent ->
                if (keyEvent.type == KeyEventType.KeyDown) {
                    when (keyEvent.key) {
                        Key.NumPad0, Key.Zero -> {
                            val newInput = inputText + "0"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.NumPad1, Key.One -> {
                            val newInput = inputText + "1"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.NumPad2, Key.Two -> {
                            val newInput = inputText + "2"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.NumPad3, Key.Three -> {
                            val newInput = inputText + "3"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.NumPad4, Key.Four -> {
                            val newInput = inputText + "4"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.NumPad5, Key.Five -> {
                            val newInput = inputText + "5"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.NumPad6, Key.Six -> {
                            val newInput = inputText + "6"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.NumPad7, Key.Seven -> {
                            val newInput = inputText + "7"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.NumPad8, Key.Eight -> {
                            val newInput = inputText + "8"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.NumPad9, Key.Nine -> {
                            val newInput = inputText + "9"
                            inputText = newInput
                            showInput = newInput.isNotEmpty()
                            onInputChange(newInput)
                            if (newInput.length >= 3) {
                                val channelNumber = newInput.toIntOrNull()
                                if (channelNumber != null && ChannelRepository.getChannel(channelNumber) != null) {
                                    delayInput = newInput
                                    triggerDelay = true
                                }
                            }
                            true
                        }
                        Key.Backspace -> {
                            if (inputText.isNotEmpty()) {
                                inputText = inputText.dropLast(1)
                                showInput = inputText.isNotEmpty()
                                onInputChange(inputText) // Update overlay with new input
                            }
                            true
                        }
                        Key.Enter -> {
                            val channelNumber = inputText.toIntOrNull()
                            if (channelNumber != null) {
                                onChannelChange(channelNumber)
                                inputText = ""
                                showInput = false
                                onInputChange("") // Clear overlay
                            }
                            true
                        }
                        Key.PageUp -> {
                            currentChannel?.let { channel ->
                                val nextChannel = ChannelRepository.getChannel(channel.number + 1)
                                if (nextChannel != null) {
                                    onChannelChange(nextChannel.number)
                                }
                            }
                            true
                        }
                        Key.PageDown -> {
                            currentChannel?.let { channel ->
                                val prevChannel = ChannelRepository.getChannel(channel.number - 1)
                                if (prevChannel != null) {
                                    onChannelChange(prevChannel.number)
                                }
                            }
                            true
                        }
                        Key.ChannelUp -> {
                            currentChannel?.let { channel ->
                                val nextChannel = ChannelRepository.getChannel(channel.number + 1)
                                if (nextChannel != null) {
                                    onChannelChange(nextChannel.number)
                                }
                            }
                            true
                        }
                        Key.ChannelDown -> {
                            currentChannel?.let { channel ->
                                val prevChannel = ChannelRepository.getChannel(channel.number - 1)
                                if (prevChannel != null) {
                                    onChannelChange(prevChannel.number)
                                }
                            }
                            true
                        }
                        Key.Back -> {
                            onBackPressed()
                            true
                        }
                        else -> false
                    }
                } else {
                    false
                }
            }
    ) {
        // Empty - this Box is invisible but captures key events
    }
}

