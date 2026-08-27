package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.ProtocolEntity
import com.example.data.local.ProtocolStepEntity
import com.example.ui.components.FocusTimerDialog
import com.example.ui.theme.AmberFire
import com.example.ui.theme.AmberStreak
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.CyanGlow
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.IndigoDark
import com.example.ui.theme.IndigoLight
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.ui.theme.VioletLounge
import com.example.ui.viewmodel.MainViewModel

@Composable
fun ScienceProtocolsScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val protocols by viewModel.allProtocols.collectAsStateWithLifecycle()
    val selectedProtoId by viewModel.selectedProtocolId.collectAsStateWithLifecycle()
    val activeSteps by viewModel.activeProtocolSteps.collectAsStateWithLifecycle()
    val focusTimerState by viewModel.focusTimerState.collectAsStateWithLifecycle()

    var showTimerDialog by remember { mutableStateOf(false) }
    var showAllProtocolsCatalog by remember { mutableStateOf(false) }

    val activeProtocol = protocols.find { it.id == selectedProtoId } ?: protocols.firstOrNull()

    LazyColumn(
        contentPadding = PaddingValues(bottom = 90.dp),
        modifier = modifier
            .fillMaxSize()
            .background(Slate950)
            .testTag("science_protocols_screen")
    ) {
        // Top Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "SCIENCE-BACKED PROTOCOLS",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "Neural Habit Models",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Slate100
                        )
                    }

                    // Toggle View (Active vs Catalog)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(Slate900)
                            .border(1.dp, Slate800, RoundedCornerShape(8.dp))
                            .clickable { showAllProtocolsCatalog = !showAllProtocolsCatalog }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = if (showAllProtocolsCatalog) "Active View" else "Browse All",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = IndigoLight
                        )
                    }
                }
            }
        }

        if (showAllProtocolsCatalog) {
            // -------------------------------------------------------------
            // Full Protocol Catalog Grid / List
            // -------------------------------------------------------------
            items(protocols, key = { it.id }) { proto ->
                ProtocolCatalogCard(
                    protocol = proto,
                    isSelected = proto.id == selectedProtoId,
                    onSelect = {
                        viewModel.selectProtocol(proto.id)
                        showAllProtocolsCatalog = false
                    },
                    onToggleEnroll = {
                        viewModel.toggleProtocolEnrollment(proto.id, proto.isEnrolled)
                    }
                )
            }
        } else {
            // -------------------------------------------------------------
            // Active Enrolled Protocol Runner
            // -------------------------------------------------------------
            activeProtocol?.let { proto ->
                item {
                    ActiveProtocolBanner(
                        protocol = proto,
                        onSwitchProtocol = { showAllProtocolsCatalog = true },
                        onToggleEnroll = {
                            viewModel.toggleProtocolEnrollment(proto.id, proto.isEnrolled)
                        }
                    )
                }

                // Neuroscience Breakdown Card
                item {
                    NeuroscienceExplainerCard(protocol = proto)
                }

                // Day Progress & Daily Task Checklist
                item {
                    val completedSteps = activeSteps.count { it.isCompleted }
                    val totalSteps = activeSteps.size.coerceAtLeast(1)
                    val allDone = completedSteps == totalSteps && totalSteps > 0

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Day ${proto.currentDay} Action Tasks (${completedSteps}/$totalSteps)",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate100,
                                modifier = Modifier.weight(1f)
                            )

                            if (allDone) {
                                Button(
                                    onClick = {
                                        viewModel.advanceProtocolDay(proto.id)
                                        viewModel.createNewPost(
                                            content = "🎯 Completed Day ${proto.currentDay} of ${proto.title}! All science tasks executed. The cognitive discipline is compounding.",
                                            tag = "ProtocolProof",
                                            badge = "${proto.title} (Day ${proto.currentDay})"
                                        )
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    modifier = Modifier.testTag("advance_day_button")
                                ) {
                                    Text("Complete Day +100 XP", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                // Steps list
                if (activeSteps.isEmpty()) {
                    item {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp)
                        ) {
                            Text("No tasks configured for this day yet.", color = Slate400)
                        }
                    }
                } else {
                    items(activeSteps, key = { it.id }) { step ->
                        ProtocolStepItem(
                            step = step,
                            onToggleComplete = { viewModel.toggleStepCompletion(step) },
                            onStartTimer = {
                                viewModel.startFocusTimer(
                                    minutes = step.stepDurationMinutes.coerceAtLeast(1),
                                    title = step.stepTitle,
                                    soundscape = "40Hz Gamma Binaural"
                                )
                                showTimerDialog = true
                            }
                        )
                    }
                }

                // Community Proof Broadcast Callout
                item {
                    ProofBroadcastBanner(
                        protocol = proto,
                        onShareProof = {
                            viewModel.createNewPost(
                                content = "⚡ Checked in for ${proto.title} Day ${proto.currentDay}. Building non-negotiable friction resilience!",
                                tag = "DailyWin",
                                badge = "${proto.title} (Day ${proto.currentDay})"
                            )
                        }
                    )
                }
            }
        }
    }

    // Focus Timer Dialog
    if (showTimerDialog) {
        FocusTimerDialog(
            timerState = focusTimerState,
            onTogglePlayPause = { viewModel.toggleTimerPause() },
            onStopTimer = { viewModel.stopTimer() },
            onChangeSoundscape = { viewModel.changeSoundscape(it) },
            onPostProof = {
                viewModel.createNewPost(
                    content = "⚡ Just completed a ${focusTimerState.title} session with ${focusTimerState.soundscape}! Total immersion achieved.",
                    tag = "ProtocolProof",
                    badge = focusTimerState.title
                )
                showTimerDialog = false
            },
            onDismiss = { showTimerDialog = false }
        )
    }
}

// -------------------------------------------------------------
// Active Protocol Hero Banner
// -------------------------------------------------------------
@Composable
fun ActiveProtocolBanner(
    protocol: ProtocolEntity,
    onSwitchProtocol: () -> Unit,
    onToggleEnroll: () -> Unit
) {
    val progress = protocol.completedDaysCount.toFloat() / protocol.durationDays.toFloat()

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Slate900),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .border(1.dp, Slate800, RoundedCornerShape(16.dp))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(protocol.bannerStart).copy(alpha = 0.8f),
                            Slate900
                        )
                    )
                )
                .padding(16.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.Black.copy(alpha = 0.4f))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = protocol.category.uppercase(),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent,
                            letterSpacing = 0.5.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.Black.copy(alpha = 0.4f))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "${protocol.durationDays} Days • ${protocol.difficulty}",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Slate300
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = "${protocol.totalParticipants} enrolled",
                        fontSize = 11.sp,
                        color = Slate400
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = protocol.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Slate100
                )

                Text(
                    text = protocol.subtitle,
                    fontSize = 12.sp,
                    color = Slate300,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Progress Bar
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Day ${protocol.completedDaysCount} of ${protocol.durationDays} Completed",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = EmeraldGlow
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "${(progress * 100).toInt()}%",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate100
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = EmeraldSuccess,
                    trackColor = Slate800
                )
            }
        }
    }
}

// -------------------------------------------------------------
// Neuroscience Explainer Card
// -------------------------------------------------------------
@Composable
fun NeuroscienceExplainerCard(protocol: ProtocolEntity) {
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Slate900),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .border(1.dp, IndigoDark, RoundedCornerShape(12.dp))
            .clickable { isExpanded = !isExpanded }
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Psychology,
                    contentDescription = null,
                    tint = IndigoLight,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "THE NEUROBIOLOGY BEHIND THIS",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = IndigoLight,
                    letterSpacing = 0.5.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = if (isExpanded) "Hide ▲" else "Read Science ▼",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = CyanGlow
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "⚡ Key Mechanism: ${protocol.neuroscienceSnippet}",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Slate100
            )

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    Text(
                        text = protocol.scientificBasis,
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        color = Slate300
                    )
                }
            }
        }
    }
}

// -------------------------------------------------------------
// Protocol Step Task Item
// -------------------------------------------------------------
@Composable
fun ProtocolStepItem(
    step: ProtocolStepEntity,
    onToggleComplete: () -> Unit,
    onStartTimer: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (step.isCompleted) Slate900.copy(alpha = 0.6f) else Slate900
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp)
            .border(
                1.dp,
                if (step.isCompleted) EmeraldSuccess.copy(alpha = 0.4f) else Slate800,
                RoundedCornerShape(12.dp)
            )
            .testTag("step_item_${step.id}")
    ) {
        Row(
            verticalAlignment = Alignment.Top,
            modifier = Modifier.padding(12.dp)
        ) {
            // Checkbox Icon
            IconButton(
                onClick = onToggleComplete,
                modifier = Modifier.size(28.dp).testTag("step_checkbox_${step.id}")
            ) {
                Icon(
                    imageVector = if (step.isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                    contentDescription = "Complete",
                    tint = if (step.isCompleted) EmeraldGlow else Slate400,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = step.stepTitle,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = if (step.isCompleted) Slate400 else Slate100
                )
                Text(
                    text = step.stepDescription,
                    fontSize = 12.sp,
                    lineHeight = 17.sp,
                    color = if (step.isCompleted) Slate600 else Slate300,
                    modifier = Modifier.padding(top = 4.dp)
                )

                // Timer button if task has a duration/timer
                if (step.hasTimer && !step.isCompleted) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = onStartTimer,
                        colors = ButtonDefaults.buttonColors(containerColor = IndigoPrimary),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("step_timer_btn_${step.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Timer,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Launch ${step.stepDurationMinutes}m Timer & Soundscape",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------
// Catalog Protocol Card
// -------------------------------------------------------------
@Composable
fun ProtocolCatalogCard(
    protocol: ProtocolEntity,
    isSelected: Boolean,
    onSelect: () -> Unit,
    onToggleEnroll: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Slate900),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .border(
                1.dp,
                if (isSelected) IndigoPrimary else Slate800,
                RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onSelect)
            .testTag("catalog_proto_${protocol.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(IndigoDark.copy(alpha = 0.5f))
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = protocol.category,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = IndigoLight
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "${protocol.durationDays} Days • ${protocol.difficulty}",
                    fontSize = 11.sp,
                    color = Slate400
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = protocol.title,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = Slate100
            )

            Text(
                text = protocol.subtitle,
                fontSize = 12.sp,
                color = Slate300,
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "👥 ${protocol.totalParticipants} Members Active",
                    fontSize = 11.sp,
                    color = Slate400
                )

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = onToggleEnroll,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (protocol.isEnrolled) Slate800 else IndigoPrimary
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (protocol.isEnrolled) "Enrolled ✓" else "Start Protocol",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (protocol.isEnrolled) EmeraldGlow else Color.White
                    )
                }
            }
        }
    }
}

// -------------------------------------------------------------
// Proof Broadcast Callout Banner
// -------------------------------------------------------------
@Composable
fun ProofBroadcastBanner(
    protocol: ProtocolEntity,
    onShareProof: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Slate850),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .border(1.dp, AmberStreak.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(14.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(AmberStreak.copy(alpha = 0.2f))
            ) {
                Icon(
                    imageVector = Icons.Default.LocalFireDepartment,
                    contentDescription = null,
                    tint = AmberFire,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Keep Your Streak Alive",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = Slate100
                )
                Text(
                    text = "Broadcast today's progress to #${protocol.category.split(" ")[0].lowercase()}-wins",
                    fontSize = 11.sp,
                    color = Slate400
                )
            }

            Button(
                onClick = onShareProof,
                colors = ButtonDefaults.buttonColors(containerColor = AmberStreak),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text("Share Proof", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate950)
            }
        }
    }
}
