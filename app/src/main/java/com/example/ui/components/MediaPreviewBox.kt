package com.example.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VolumeMute
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.model.Gender
import com.example.model.Language
import com.example.viewmodel.TranscriptViewModel
import kotlin.math.sin

@Composable
fun MediaPreviewSection(
    viewModel: TranscriptViewModel,
    modifier: Modifier = Modifier
) {
    val activePreset by viewModel.activePreset.collectAsState()
    val isPlaying by viewModel.isPlaying.collectAsState()
    val currentTime by viewModel.currentTime.collectAsState()
    val isMuted by viewModel.isMuted.collectAsState()
    val currentLanguage by viewModel.currentLanguage.collectAsState()
    val showPreviewDialog by viewModel.showPreviewDialog.collectAsState()

    var showLanguageMenu by remember { mutableStateOf(false) }

    val fileNameLower = activePreset.fileName.lowercase()
    val isVideo = fileNameLower.endsWith(".mp4") || 
                  fileNameLower.endsWith(".mkv") || 
                  fileNameLower.endsWith(".avi") || 
                  fileNameLower.endsWith(".mov") || 
                  fileNameLower.endsWith(".webm") || 
                  activePreset.format.lowercase().contains("video")

    var isVideoMode by remember(activePreset.id) { mutableStateOf(isVideo) }

    val currentSegment = activePreset.segments.find { currentTime >= it.startTime && currentTime <= it.endTime }
    val currentText = currentSegment?.let { segment ->
        viewModel.getSegmentText(segment, currentLanguage.code)
    } ?: ""

    Column(
        modifier = modifier
            .padding(8.dp)
    ) {
        // 1. File Name Display above the preview window
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (isVideo) Icons.Filled.Videocam else Icons.Filled.GraphicEq,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = activePreset.fileName,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .testTag("file_name_display")
            )
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer)
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(
                    text = activePreset.fileSize,
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // 2. Preview Window (acts as the main preview workspace, clicking it opens the full overlay dialog)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(115.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFF0F0F0F))
                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                .clickable { viewModel.setPreviewDialogVisible(true) }
                .testTag("preview_box_surface"),
            contentAlignment = Alignment.Center
        ) {
            if (isVideo && isVideoMode) {
                VideoPlayerFeed(
                    isPlaying = isPlaying,
                    currentTime = currentTime,
                    duration = activePreset.durationSeconds,
                    currentLanguage = currentLanguage,
                    activePreset = activePreset,
                    currentSegment = currentSegment,
                    currentText = currentText,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                // High-fidelity Waveform Visualizer
                WaveformVisualizer(
                    isPlaying = isPlaying,
                    currentTime = currentTime,
                    duration = activePreset.durationSeconds,
                    segments = activePreset.segments,
                    modifier = Modifier.fillMaxSize()
                )

                // Central overlay identifying the screen
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp)
                ) {
                    Text(
                        text = "SPEECH GENDER PREVIEW PANEL",
                        color = Color.White.copy(alpha = 0.5f),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 10.sp,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "${activePreset.sampleRate} • ${activePreset.bitRate}",
                        color = Color.White.copy(alpha = 0.35f),
                        fontSize = 8.sp
                    )
                }
            }

            // Status watermark, toggle mode, and expand prompt
            Column(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp),
                horizontalAlignment = Alignment.End
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (isVideo) {
                        IconButton(
                            onClick = { isVideoMode = !isVideoMode },
                            modifier = Modifier
                                .size(24.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color.Black.copy(alpha = 0.6f))
                                .testTag("toggle_media_mode_button"),
                            colors = IconButtonDefaults.iconButtonColors(contentColor = Color.White)
                        ) {
                            Icon(
                                imageVector = if (isVideoMode) Icons.Filled.GraphicEq else Icons.Filled.Videocam,
                                contentDescription = "Switch Mode",
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(
                                if (isPlaying) Color(0xFF4CAF50).copy(alpha = 0.85f)
                                else Color(0xFFF44336).copy(alpha = 0.85f)
                            )
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = if (isPlaying) "PLAYING" else "PAUSED",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 9.sp,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Double-click to expand",
                    color = Color.White.copy(alpha = 0.4f),
                    fontSize = 8.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
        }

        // 3. Playback seek control slider
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = formatTime(currentTime),
                color = MaterialTheme.colorScheme.primary,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.width(36.dp)
            )

            Slider(
                value = currentTime,
                onValueChange = { viewModel.seekTo(it) },
                valueRange = 0f..activePreset.durationSeconds,
                modifier = Modifier
                    .weight(1f)
                    .height(28.dp)
                    .testTag("playback_progress_slider"),
                colors = SliderDefaults.colors(
                    thumbColor = MaterialTheme.colorScheme.primary,
                    activeTrackColor = MaterialTheme.colorScheme.primary,
                    inactiveTrackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                )
            )

            Text(
                text = formatTime(activePreset.durationSeconds),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.width(36.dp)
            )
        }

        // 4. Playback controls below the preview box
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 6.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.skipBackward() },
                modifier = Modifier
                    .size(34.dp)
                    .testTag("rewind_button"),
                colors = IconButtonDefaults.iconButtonColors(contentColor = MaterialTheme.colorScheme.onSurfaceVariant)
            ) {
                Icon(
                    imageVector = Icons.Filled.FastRewind,
                    contentDescription = "Rewind 10s",
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = { viewModel.togglePlayPause() },
                modifier = Modifier
                    .size(40.dp)
                    .testTag("play_pause_button"),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = { viewModel.stop() },
                modifier = Modifier
                    .size(34.dp)
                    .testTag("stop_button"),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Stop,
                    contentDescription = "Stop",
                    modifier = Modifier.size(16.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = { viewModel.skipForward() },
                modifier = Modifier
                    .size(34.dp)
                    .testTag("fast_forward_button"),
                colors = IconButtonDefaults.iconButtonColors(contentColor = MaterialTheme.colorScheme.onSurfaceVariant)
            ) {
                Icon(
                    imageVector = Icons.Filled.FastForward,
                    contentDescription = "Forward 10s",
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        // 5. Group buttons (Horizontal panels below the playback control)
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Group Item 1: Browse button
                Button(
                    onClick = { viewModel.setBrowseDialogVisible(true) },
                    modifier = Modifier
                        .weight(1f)
                        .height(36.dp)
                        .testTag("group_browse_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(6.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Icon(imageVector = Icons.Filled.FolderOpen, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Browse", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }

                // Group Item 2: Mute button
                Button(
                    onClick = { viewModel.toggleMute() },
                    modifier = Modifier
                        .weight(1f)
                        .height(36.dp)
                        .testTag("group_mute_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isMuted) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = if (isMuted) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(6.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Icon(
                        imageVector = if (isMuted) Icons.Filled.VolumeMute else Icons.Filled.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (isMuted) "Muted" else "Mute", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Group Item 3: Language drop-down menu
                Box(modifier = Modifier.weight(1f)) {
                    Button(
                        onClick = { showLanguageMenu = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(36.dp)
                            .testTag("group_language_dropdown"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        shape = RoundedCornerShape(6.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 4.dp, vertical = 2.dp)
                    ) {
                        Icon(imageVector = Icons.Filled.Language, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(currentLanguage.flag + " " + currentLanguage.displayName, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = null, modifier = Modifier.size(12.dp))
                    }

                    DropdownMenu(
                        expanded = showLanguageMenu,
                        onDismissRequest = { showLanguageMenu = false },
                        modifier = Modifier.testTag("language_menu")
                    ) {
                        Language.values().forEach { language ->
                            DropdownMenuItem(
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(language.flag, modifier = Modifier.padding(end = 8.dp))
                                        Text(language.displayName)
                                    }
                                },
                                onClick = {
                                    viewModel.setLanguage(language)
                                    showLanguageMenu = false
                                },
                                modifier = Modifier.testTag("lang_option_${language.code}")
                            )
                        }
                    }
                }

                // Group Item 4: Transcripts button
                Button(
                    onClick = { viewModel.setStatsDialogVisible(true) },
                    modifier = Modifier
                        .weight(1f)
                        .height(36.dp)
                        .testTag("group_transcripts_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    shape = RoundedCornerShape(6.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Icon(imageVector = Icons.Default.Info, contentDescription = null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Transcripts", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    // Modal popup "Dialog Box" representing a dedicated enlarged video/audio player preview window!
    if (showPreviewDialog) {
        FullPreviewDialog(
            viewModel = viewModel,
            onDismiss = { viewModel.setPreviewDialogVisible(false) }
        )
    }
}

@Composable
fun FullPreviewDialog(
    viewModel: TranscriptViewModel,
    onDismiss: () -> Unit
) {
    val activePreset by viewModel.activePreset.collectAsState()
    val isPlaying by viewModel.isPlaying.collectAsState()
    val currentTime by viewModel.currentTime.collectAsState()
    val currentLanguage by viewModel.currentLanguage.collectAsState()

    val fileNameLower = activePreset.fileName.lowercase()
    val isVideo = fileNameLower.endsWith(".mp4") || 
                  fileNameLower.endsWith(".mkv") || 
                  fileNameLower.endsWith(".avi") || 
                  fileNameLower.endsWith(".mov") || 
                  fileNameLower.endsWith(".webm") || 
                  activePreset.format.lowercase().contains("video")

    var isVideoMode by remember(activePreset.id) { mutableStateOf(isVideo) }

    val currentSegment = activePreset.segments.find { currentTime >= it.startTime && currentTime <= it.endTime }
    val currentText = currentSegment?.let { segment ->
        viewModel.getSegmentText(segment, currentLanguage.code)
    } ?: ""

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .width(480.dp)
                .height(320.dp)
                .testTag("full_preview_dialog"),
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFF0C0C0C),
            tonalElevation = 10.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = activePreset.fileName,
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        colors = IconButtonDefaults.iconButtonColors(contentColor = Color.White.copy(alpha = 0.6f))
                    ) {
                        Icon(imageVector = Icons.Filled.Close, contentDescription = "Close")
                    }
                }

                // Dedicated Preview Waveform/Video Area
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(vertical = 12.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF141414))
                        .border(1.dp, Color(0xFF222222), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    if (isVideo && isVideoMode) {
                        VideoPlayerFeed(
                            isPlaying = isPlaying,
                            currentTime = currentTime,
                            duration = activePreset.durationSeconds,
                            currentLanguage = currentLanguage,
                            activePreset = activePreset,
                            currentSegment = currentSegment,
                            currentText = currentText,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        WaveformVisualizer(
                            isPlaying = isPlaying,
                            currentTime = currentTime,
                            duration = activePreset.durationSeconds,
                            segments = activePreset.segments,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    // Floating toggle mode overlay inside the preview window
                    if (isVideo) {
                        IconButton(
                            onClick = { isVideoMode = !isVideoMode },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(8.dp)
                                .size(32.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color.Black.copy(alpha = 0.7f))
                                .testTag("toggle_full_media_mode_button"),
                            colors = IconButtonDefaults.iconButtonColors(contentColor = Color.White)
                        ) {
                            Icon(
                                imageVector = if (isVideoMode) Icons.Filled.GraphicEq else Icons.Filled.Videocam,
                                contentDescription = "Switch Mode",
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    // Big center floating state icon
                    IconButton(
                        onClick = { viewModel.togglePlayPause() },
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Color.Black.copy(alpha = 0.5f))
                            .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(50))
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                // Progress controls
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = formatTime(currentTime),
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = formatTime(activePreset.durationSeconds),
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    Slider(
                        value = currentTime,
                        onValueChange = { viewModel.seekTo(it) },
                        valueRange = 0f..activePreset.durationSeconds,
                        colors = SliderDefaults.colors(
                            thumbColor = MaterialTheme.colorScheme.primary,
                            activeTrackColor = MaterialTheme.colorScheme.primary,
                            inactiveTrackColor = Color(0xFF333333)
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun WaveformVisualizer(
    isPlaying: Boolean,
    currentTime: Float,
    duration: Float,
    segments: List<com.example.model.TranscriptSegment>,
    modifier: Modifier = Modifier
) {
    // Generate sine-based oscillation factor for playing state
    val infiniteTransition = rememberInfiniteTransition(label = "wave_anim")
    val phaseOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2f * Math.PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = { it }),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        val centerY = height / 2f
        val pointsCount = 45

        // Draw visual background bars
        for (i in 0 until pointsCount) {
            val barX = (width / pointsCount) * i + (width / pointsCount) / 2f
            val timeAtBar = (duration / pointsCount) * i

            // Get speaker color for this bar time
            val segmentForBar = segments.find { timeAtBar >= it.startTime && timeAtBar <= it.endTime }
            val barColor = when (segmentForBar?.gender) {
                Gender.MAN -> Color(0xFF29B6F6) // Man - Blue
                Gender.WOMAN -> Color(0xFFEC407A) // Woman - Red
                Gender.BACKGROUND -> Color(0xFF4CAF50) // Ambient - Green
                null -> Color(0xFF78909C)
            }

            // Determine if playhead has already passed this bar
            val isPassed = timeAtBar <= currentTime
            val finalAlpha = if (isPassed) 1.0f else 0.35f

            // Oscillation multiplier
            val oscillation = if (isPlaying) {
                sin(i.toFloat() * 0.4f + phaseOffset) * 0.15f + 0.85f
            } else {
                1.0f
            }

            // Compute deterministic bar height based on index
            val relativeHeight = (sin(i.toFloat() * 0.3f) * 0.35f + 0.65f) * (height * 0.7f) * oscillation
            val barWidth = (width / pointsCount) * 0.6f

            drawRect(
                color = barColor.copy(alpha = finalAlpha),
                topLeft = Offset(barX - barWidth / 2f, centerY - relativeHeight / 2f),
                size = Size(barWidth, relativeHeight)
            )
        }

        // Draw playback tracker line (Playhead indicator)
        val playheadRatio = currentTime / duration
        val playheadX = width * playheadRatio

        drawLine(
            color = Color(0xFFFFEB3B), // Bright Yellow
            start = Offset(playheadX, 0f),
            end = Offset(playheadX, height),
            strokeWidth = 2.dp.toPx()
        )
    }
}

private fun formatTime(seconds: Float): String {
    val m = (seconds / 60).toInt()
    val s = (seconds % 60).toInt()
    return String.format("%02d:%02d", m, s)
}

@Composable
fun VideoPlayerFeed(
    isPlaying: Boolean,
    currentTime: Float,
    duration: Float,
    currentLanguage: com.example.model.Language,
    activePreset: com.example.model.MediaFilePreset,
    currentSegment: com.example.model.TranscriptSegment?,
    currentText: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(Color(0xFF080808))
    ) {
        // Draw grid lines or background texture representing video frame canvas
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            // Draw subtle cameraman framing corners
            val cornerLen = 16.dp.toPx()
            val strokeW = 1.5.dp.toPx()
            val cornerColor = Color.White.copy(alpha = 0.25f)
            
            // Top Left
            drawLine(cornerColor, Offset(10.dp.toPx(), 10.dp.toPx()), Offset(10.dp.toPx() + cornerLen, 10.dp.toPx()), strokeW)
            drawLine(cornerColor, Offset(10.dp.toPx(), 10.dp.toPx()), Offset(10.dp.toPx(), 10.dp.toPx() + cornerLen), strokeW)
            // Top Right
            drawLine(cornerColor, Offset(w - 10.dp.toPx(), 10.dp.toPx()), Offset(w - 10.dp.toPx() - cornerLen, 10.dp.toPx()), strokeW)
            drawLine(cornerColor, Offset(w - 10.dp.toPx(), 10.dp.toPx()), Offset(w - 10.dp.toPx(), 10.dp.toPx() + cornerLen), strokeW)
            // Bottom Left
            drawLine(cornerColor, Offset(10.dp.toPx(), h - 10.dp.toPx()), Offset(10.dp.toPx() + cornerLen, h - 10.dp.toPx()), strokeW)
            drawLine(cornerColor, Offset(10.dp.toPx(), h - 10.dp.toPx()), Offset(10.dp.toPx(), h - 10.dp.toPx() - cornerLen), strokeW)
            // Bottom Right
            drawLine(cornerColor, Offset(w - 10.dp.toPx(), h - 10.dp.toPx()), Offset(w - 10.dp.toPx() - cornerLen, h - 10.dp.toPx()), strokeW)
            drawLine(cornerColor, Offset(w - 10.dp.toPx(), h - 10.dp.toPx()), Offset(w - 10.dp.toPx(), h - 10.dp.toPx() - cornerLen), strokeW)
        }

        // Center content: dynamic video-like animation!
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val speakerColor = when (currentSegment?.gender) {
                com.example.model.Gender.MAN -> Color(0xFF29B6F6) // Man - Blue
                com.example.model.Gender.WOMAN -> Color(0xFFEC407A) // Woman - Red
                com.example.model.Gender.BACKGROUND -> Color(0xFF4CAF50) // Ambient - Green
                null -> Color(0xFF78909C)
            }

            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(50))
                    .background(speakerColor.copy(alpha = 0.15f))
                    .border(1.dp, speakerColor.copy(alpha = 0.5f), RoundedCornerShape(50)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = when (currentSegment?.gender) {
                        com.example.model.Gender.MAN -> Icons.Filled.Person
                        com.example.model.Gender.WOMAN -> Icons.Filled.Person
                        com.example.model.Gender.BACKGROUND -> Icons.Filled.MusicNote
                        null -> Icons.Filled.Videocam
                    },
                    contentDescription = null,
                    tint = speakerColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = currentSegment?.let { "${it.speakerName} (${it.gender.name})" } ?: "VIDEO SCENE",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "FRAME ${((currentTime * 24) % 100000).toInt()}",
                color = Color.White.copy(alpha = 0.4f),
                fontSize = 8.sp,
                fontFamily = FontFamily.Monospace
            )
        }

        // Real-time Subtitle Overlay
        if (currentText.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 12.dp, vertical = 6.dp)
                    .background(Color.Black.copy(alpha = 0.75f), RoundedCornerShape(4.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = currentText,
                    color = Color(0xFFFFEB3B), // Classic yellow subtitles
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        
        // Video watermark overlay
        Row(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(RoundedCornerShape(50))
                    .background(if (isPlaying) Color.Red else Color.Gray)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "VIDEO PREVIEW",
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
        }
    }
}
