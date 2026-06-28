package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Equalizer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.BrowseFileDialog
import com.example.ui.components.MediaPreviewSection
import com.example.ui.components.TimelineEditorSection
import com.example.ui.components.TranscriptListSection
import com.example.ui.components.TranscriptStatsDialog
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.TranscriptViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: TranscriptViewModel by viewModels()

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { _ -> }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val permissionsToRequest = mutableListOf<String>()
        permissionsToRequest.add(android.Manifest.permission.RECORD_AUDIO)
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            permissionsToRequest.add(android.Manifest.permission.READ_MEDIA_AUDIO)
            permissionsToRequest.add(android.Manifest.permission.READ_MEDIA_IMAGES)
            permissionsToRequest.add(android.Manifest.permission.READ_MEDIA_VIDEO)
            permissionsToRequest.add(android.Manifest.permission.POST_NOTIFICATIONS)
        } else {
            permissionsToRequest.add(android.Manifest.permission.READ_EXTERNAL_STORAGE)
            permissionsToRequest.add(android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
        }
        requestPermissionLauncher.launch(permissionsToRequest.toTypedArray())

        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background)
                ) { innerPadding ->
                    MainScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    viewModel: TranscriptViewModel,
    modifier: Modifier = Modifier
) {
    val activePreset by viewModel.activePreset.collectAsState()
    val showBrowseDialog by viewModel.showBrowseDialog.collectAsState()
    val showStatsDialog by viewModel.showStatsDialog.collectAsState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF07080A)) // Sleek charcoal studio workspace background
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // 1. Studio Header Section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Decorative user metadata bar
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFF14171F))
                            .border(0.5.dp, Color(0xFF2E3240), RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = Color(0xFFFFB74D),
                                modifier = Modifier.size(10.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = "AI COGNITIVE DETECTOR ENFORCED",
                                fontSize = 8.sp,
                                fontFamily = FontFamily.Monospace,
                                color = Color(0xFFFFB74D),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Text(
                        text = "UTC: 2026-06-27",
                        fontSize = 9.sp,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.outline
                    )
                }
            }

            // 2. Main Workspace Row split horizontally
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // LEFT COLUMN (takes ~40% of the screen width): Name, Dialog Preview Box, Controls, Group Buttons
                Card(
                    modifier = Modifier
                        .weight(0.40f)
                        .fillMaxHeight(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF121419)),
                    border = androidx.compose.foundation.BorderStroke(
                        0.5.dp,
                        Color(0xFF232730)
                    )
                ) {
                    MediaPreviewSection(
                        viewModel = viewModel,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // RIGHT COLUMN (takes ~60% of the screen width):
                // - Transcripts List (height is 2/3 of screen height)
                // - Timeline Editor (height is 1/3 of screen height, sits below transcripts list)
                Column(
                    modifier = Modifier
                        .weight(0.60f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Transcripts List (2/3 of screen height)
                    TranscriptListSection(
                        viewModel = viewModel,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(2f) // 2/3 weight
                    )

                    // Timeline Editor (1/3 of screen height, positioned below transcripts)
                    TimelineEditorSection(
                        viewModel = viewModel,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f) // 1/3 weight
                    )
                }
            }
        }
    }

    // Modal dialogs management
    if (showBrowseDialog) {
        BrowseFileDialog(
            viewModel = viewModel,
            onDismiss = { viewModel.setBrowseDialogVisible(false) }
        )
    }

    if (showStatsDialog) {
        TranscriptStatsDialog(
            viewModel = viewModel,
            onDismiss = { viewModel.setStatsDialogVisible(false) }
        )
    }
}
