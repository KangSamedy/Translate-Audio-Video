package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Gender
import com.example.model.TranscriptSegment
import com.example.viewmodel.TranscriptViewModel

@Composable
fun TimelineEditorSection(
    viewModel: TranscriptViewModel,
    modifier: Modifier = Modifier
) {
    val activePreset by viewModel.activePreset.collectAsState()
    val currentTime by viewModel.currentTime.collectAsState()

    Column(
        modifier = modifier
            .testTag("timeline_editor_container")
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF111214))
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
            .padding(8.dp)
    ) {
        // Timeline Header / Ruler
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.GraphicEq,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "MULTI-TRACK TIMELINE EDITOR",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    letterSpacing = 0.5.sp
                )
            }

            // Quick ruler legend
            Text(
                text = "0s • • • • • ${formatTime(activePreset.durationSeconds / 2)} • • • • • ${formatTime(activePreset.durationSeconds)}",
                fontSize = 9.sp,
                fontFamily = FontFamily.Monospace,
                color = MaterialTheme.colorScheme.outline,
                textAlign = TextAlign.End
            )
        }

        // Multi-track system container
        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            val totalWidthPx = constraints.maxWidth
            val totalWidthDp = maxWidth
            val trackHeaderWidth = 95.dp
            val trackContentWidth = totalWidthDp - trackHeaderWidth
            val duration = activePreset.durationSeconds

            // Stack tracks vertically
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Track 1: Man Voice (Blue)
                TimelineTrack(
                    label = "Man Voice",
                    icon = Icons.Filled.RecordVoiceOver,
                    labelColor = Color(0xFF03A9F4),
                    trackColor = Color(0xFF0288D1),
                    segments = activePreset.segments.filter { it.gender == Gender.MAN },
                    totalDuration = duration,
                    currentTime = currentTime,
                    trackWidth = trackContentWidth,
                    trackHeaderWidth = trackHeaderWidth,
                    onSeek = { viewModel.seekTo(it) }
                )

                // Track 2: Woman Voice (Red)
                TimelineTrack(
                    label = "Woman Voice",
                    icon = Icons.Filled.RecordVoiceOver,
                    labelColor = Color(0xFFE91E63),
                    trackColor = Color(0xFFC2185B),
                    segments = activePreset.segments.filter { it.gender == Gender.WOMAN },
                    totalDuration = duration,
                    currentTime = currentTime,
                    trackWidth = trackContentWidth,
                    trackHeaderWidth = trackHeaderWidth,
                    onSeek = { viewModel.seekTo(it) }
                )

                // Track 3: Background Sounds (Amber/Teal/Slate)
                TimelineTrack(
                    label = "BG Sounds",
                    icon = Icons.Filled.Hearing,
                    labelColor = Color(0xFF81C784),
                    trackColor = Color(0xFF388E3C),
                    segments = activePreset.segments.filter { it.gender == Gender.BACKGROUND },
                    totalDuration = duration,
                    currentTime = currentTime,
                    trackWidth = trackContentWidth,
                    trackHeaderWidth = trackHeaderWidth,
                    onSeek = { viewModel.seekTo(it) }
                )
            }

            // Playhead Cursor Layer overlay spanning across the tracks
            val playheadRatio = (currentTime / duration).coerceIn(0f, 1f)
            val playheadOffset = trackHeaderWidth + (trackContentWidth * playheadRatio)

            Box(
                modifier = Modifier
                    .offset(x = playheadOffset - 1.dp)
                    .fillMaxHeight()
                    .width(2.dp)
                    .background(Color(0xFFFFEB3B)) // Yellow playback cursor
                    .testTag("timeline_playhead")
            ) {
                // Top cursor flag
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color(0xFFFFEB3B), shape = RoundedCornerShape(1.dp))
                        .align(Alignment.TopCenter)
                )
            }
        }
    }
}

@Composable
fun TimelineTrack(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    labelColor: Color,
    trackColor: Color,
    segments: List<TranscriptSegment>,
    totalDuration: Float,
    currentTime: Float,
    trackWidth: androidx.compose.ui.unit.Dp,
    trackHeaderWidth: androidx.compose.ui.unit.Dp,
    onSeek: (Float) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(28.dp)
            .background(Color(0xFF16181C), RoundedCornerShape(4.dp))
            .border(0.5.dp, Color(0xFF262930), RoundedCornerShape(4.dp)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Track Name Column
        Row(
            modifier = Modifier
                .width(trackHeaderWidth)
                .fillMaxHeight()
                .background(Color(0xFF1D2026))
                .padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = labelColor,
                modifier = Modifier.size(11.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = labelColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Track Content Area (where segments are plotted)
        Box(
            modifier = Modifier
                .width(trackWidth)
                .fillMaxHeight()
                .pointerInput(totalDuration) {
                    detectTapGestures { offset ->
                        val ratio = offset.x / size.width.toFloat()
                        val seekTime = ratio * totalDuration
                        onSeek(seekTime)
                    }
                }
                .testTag("timeline_track_$label")
        ) {
            // Plot segments inside the track
            segments.forEach { segment ->
                val startRatio = segment.startTime / totalDuration
                val endRatio = segment.endTime / totalDuration
                val segmentWidth = trackWidth * (endRatio - startRatio)
                val segmentOffset = trackWidth * startRatio

                val isCurrent = currentTime >= segment.startTime && currentTime <= segment.endTime

                Box(
                    modifier = Modifier
                        .offset(x = segmentOffset)
                        .width(segmentWidth)
                        .fillMaxHeight()
                        .padding(vertical = 2.dp, horizontal = 1.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            if (isCurrent) trackColor 
                            else trackColor.copy(alpha = 0.45f)
                        )
                        .border(
                            width = if (isCurrent) 1.dp else 0.dp,
                            color = Color.White.copy(alpha = 0.6f),
                            shape = RoundedCornerShape(4.dp)
                        )
                        .clickable { onSeek(segment.startTime) }
                        .testTag("segment_block_${segment.id}"),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = segment.speakerName,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isCurrent) Color.White else Color.White.copy(alpha = 0.65f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
        }
    }
}

private fun formatTime(seconds: Float): String {
    val m = (seconds / 60).toInt()
    val s = (seconds % 60).toInt()
    return String.format("%02d:%02d", m, s)
}
