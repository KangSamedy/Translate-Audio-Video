package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Gender
import com.example.model.TranscriptSegment
import com.example.viewmodel.TranscriptViewModel

@Composable
fun TranscriptListSection(
    viewModel: TranscriptViewModel,
    modifier: Modifier = Modifier
) {
    val activePreset by viewModel.activePreset.collectAsState()
    val currentLanguage by viewModel.currentLanguage.collectAsState()
    val selectedSegmentIds by viewModel.selectedSegmentIds.collectAsState()
    val currentTime by viewModel.currentTime.collectAsState()

    val listState = rememberLazyListState()
    val focusManager = LocalFocusManager.current

    // Auto-scroll the list to show the currently active playing segment!
    // This provides incredible feedback during playback.
    LaunchedEffect(currentTime, activePreset) {
        val activeIndex = activePreset.segments.indexOfFirst {
            currentTime >= it.startTime && currentTime <= it.endTime
        }
        if (activeIndex != -1 && !listState.isScrollInProgress) {
            listState.animateScrollToItem(activeIndex)
        }
    }

    Column(
        modifier = modifier
            .testTag("transcript_list_container")
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f))
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
    ) {
        // Table Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Col 1: Master Checkbox
            Box(
                modifier = Modifier
                    .width(42.dp)
                    .testTag("master_checkbox_cell"),
                contentAlignment = Alignment.Center
            ) {
                Checkbox(
                    checked = selectedSegmentIds.size == activePreset.segments.size && activePreset.segments.isNotEmpty(),
                    onCheckedChange = { viewModel.bulkToggleSelectAll() },
                    colors = CheckboxDefaults.colors(checkedColor = MaterialTheme.colorScheme.primary),
                    modifier = Modifier.scale(0.85f)
                )
            }

            // Col 2: START Title
            Text(
                text = "START",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.width(60.dp)
            )

            // Col 3: END Title
            Text(
                text = "END",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.width(60.dp)
            )

            // Col 4: Transcript text title
            Text(
                text = "TRANSCRIPTS",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.weight(1f)
            )

            // Col 5: Sex detect title
            Text(
                text = "SEX DETECT",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.width(95.dp),
                textAlign = TextAlign.Center
            )
        }

        // Table Rows List
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            items(activePreset.segments, key = { it.id }) { segment ->
                val isSelected = selectedSegmentIds.contains(segment.id)
                val isActive = currentTime >= segment.startTime && currentTime <= segment.endTime
                val textValue = viewModel.getSegmentText(segment, currentLanguage.code)

                TranscriptRow(
                    segment = segment,
                    textValue = textValue,
                    isSelected = isSelected,
                    isActive = isActive,
                    onCheckedChange = { viewModel.toggleSegmentSelection(segment.id) },
                    onTextChanged = { newText -> 
                        viewModel.updateTranscriptText(segment.id, currentLanguage.code, newText) 
                    },
                    onRowClicked = { viewModel.seekTo(segment.startTime) },
                    focusManager = focusManager
                )
            }
        }
    }
}

// Extension to allow simpler call from View
private fun TranscriptViewModel.bulkToggleSelectAll() {
    this.toggleSelectAllSegments()
}

@Composable
fun TranscriptRow(
    segment: TranscriptSegment,
    textValue: String,
    isSelected: Boolean,
    isActive: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    onTextChanged: (String) -> Unit,
    onRowClicked: () -> Unit,
    focusManager: androidx.compose.ui.focus.FocusManager
) {
    // Dynamic border color to highlight the currently playing block
    val backgroundColor = when {
        isActive -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
        isSelected -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        else -> Color.Transparent
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .clickable { onRowClicked() }
            .padding(horizontal = 8.dp, vertical = 6.dp)
            .border(
                width = if (isActive) 1.dp else 0.dp,
                color = if (isActive) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f) else Color.Transparent,
                shape = RoundedCornerShape(4.dp)
            )
            .testTag("transcript_row_${segment.id}"),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Column 1: Checkbox
        Box(
            modifier = Modifier.width(42.dp),
            contentAlignment = Alignment.Center
        ) {
            Checkbox(
                checked = isSelected,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colorScheme.primary,
                    checkmarkColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .scale(0.8f)
                    .testTag("checkbox_${segment.id}")
            )
        }

        // Column 2: START
        Column(
            modifier = Modifier.width(60.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = formatTime(segment.startTime),
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.testTag("timestamp_start_${segment.id}")
            )
            Text(
                text = "[${segment.speakerName}]",
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.outline
            )
        }

        // Column 3: END
        Column(
            modifier = Modifier.width(60.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = formatTime(segment.endTime),
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.testTag("timestamp_end_${segment.id}")
            )
        }

        // Column 4: Transcripts text (Fully editable text field, wraps automatically based on text height)
        Box(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 6.dp)
        ) {
            BasicTextField(
                value = textValue,
                onValueChange = onTextChanged,
                textStyle = TextStyle(
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Normal
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .testTag("input_${segment.id}")
            )
        }

        // Column 5: Sex Detect Badges (Man is Blue, Woman is Red, Ambient/BG is Neutral)
        Box(
            modifier = Modifier
                .width(95.dp)
                .testTag("gender_badge_${segment.id}"),
            contentAlignment = Alignment.Center
        ) {
            GenderBadge(gender = segment.gender)
        }
    }
}

@Composable
fun GenderBadge(gender: Gender) {
    val quad = when (gender) {
        Gender.MAN -> Quadruple(
            "MAN",
            Color(0xFF2196F3).copy(alpha = 0.12f),
            Color(0xFF1976D2),
            Icons.Filled.Male
        )
        Gender.WOMAN -> Quadruple(
            "WOMAN",
            Color(0xFFE53935).copy(alpha = 0.12f),
            Color(0xFFD32F2F),
            Icons.Filled.Female
        )
        Gender.BACKGROUND -> Quadruple(
            "AMBIENT",
            Color(0xFF9E9E9E).copy(alpha = 0.12f),
            Color(0xFF616161),
            Icons.Filled.MusicNote
        )
    }
    val label = quad.first
    val containerColor = quad.second
    val contentColor = quad.third
    val icon = quad.fourth

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(containerColor)
            .border(0.5.dp, contentColor.copy(alpha = 0.3f), RoundedCornerShape(4.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(10.dp)
        )
        Spacer(modifier = Modifier.width(3.dp))
        Text(
            text = label,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = contentColor
        )
    }
}

// Helpers
private fun formatTime(seconds: Float): String {
    val m = (seconds / 60).toInt()
    val s = (seconds % 60).toInt()
    return String.format("%02d:%02d", m, s)
}

// Tiny helper class for Tuple4
data class Quadruple<out A, out B, out C, out D>(
    val first: A,
    val second: B,
    val third: C,
    val fourth: D
)


