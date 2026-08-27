package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.example.data.local.CreatorDropEntity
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
fun CreatorLoungeScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val creatorDrops by viewModel.creatorDrops.collectAsStateWithLifecycle()
    val audioPlayerState by viewModel.audioPlayerState.collectAsStateWithLifecycle()

    var amaQuestion by remember { mutableStateOf("") }
    var amaSubmitted by remember { mutableStateOf(false) }

    LazyColumn(
        contentPadding = PaddingValues(bottom = 90.dp),
        modifier = modifier
            .fillMaxSize()
            .background(Slate950)
            .testTag("creator_lounge_screen")
    ) {
        // Top Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Text(
                    text = "CREATOR MASTERMIND",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = VioletLounge,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "Self-Help Vault & Masterclasses",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Slate100
                )
            }
        }

        // Creator Hero Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Slate900),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .border(1.dp, VioletLounge.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    VioletLounge.copy(alpha = 0.3f),
                                    Slate900
                                )
                            )
                        )
                        .padding(16.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .background(Brush.linearGradient(listOf(VioletLounge, IndigoPrimary)))
                            ) {
                                Text("👑", fontSize = 22.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Arvind • Self-Help Creator",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Slate100
                                )
                                Text(
                                    text = "Applied Neuroscience & Personal Mastery",
                                    fontSize = 12.sp,
                                    color = IndigoLight
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Welcome to our inner circle. Here, we transform passive viewers into disciplined practitioners through structured science protocols and daily voice drops.",
                            fontSize = 13.sp,
                            lineHeight = 18.sp,
                            color = Slate300
                        )
                    }
                }
            }
        }

        // Daily Audio Thought Drops Section
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "Daily Audio Thought Drops",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate100
                )
                Text(
                    text = "3-5 minute daily biological insights & identity shifts",
                    fontSize = 12.sp,
                    color = Slate400,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        items(creatorDrops, key = { it.id }) { drop ->
            val isCurrentPlaying = audioPlayerState.activeDrop?.id == drop.id && audioPlayerState.isPlaying

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (audioPlayerState.activeDrop?.id == drop.id) Slate850 else Slate900
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 5.dp)
                    .border(
                        1.dp,
                        if (audioPlayerState.activeDrop?.id == drop.id) VioletLounge else Slate800,
                        RoundedCornerShape(12.dp)
                    )
                    .testTag("audio_drop_${drop.id}")
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Play/Pause button
                        IconButton(
                            onClick = { viewModel.playCreatorDrop(drop) },
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(if (isCurrentPlaying) AmberStreak else VioletLounge)
                                .testTag("play_drop_btn_${drop.id}")
                        ) {
                            Icon(
                                imageVector = if (isCurrentPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = "Play",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = drop.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = Slate100,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "${drop.durationText} • ${drop.date}",
                                    fontSize = 11.sp,
                                    color = Slate400
                                )
                                Text(
                                    text = "• 🎧 ${drop.listensCount}",
                                    fontSize = 11.sp,
                                    color = CyanGlow
                                )
                            }
                        }

                        IconButton(onClick = { viewModel.toggleBookmarkDrop(drop.id) }) {
                            Icon(
                                imageVector = if (drop.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = "Bookmark",
                                tint = if (drop.isBookmarked) AmberFire else Slate400
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = drop.description,
                        fontSize = 12.sp,
                        color = Slate300
                    )

                    // Action Guide Notes
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Slate950)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = drop.notes,
                            fontSize = 11.sp,
                            lineHeight = 16.sp,
                            color = Slate400
                        )
                    }
                }
            }
        }

        // AMA (Ask Me Anything) Section
        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Slate900),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .border(1.dp, IndigoPrimary.copy(alpha = 0.3f), RoundedCornerShape(14.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.HelpOutline,
                            contentDescription = null,
                            tint = CyanAccent,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Ask Arvind • Video Q&A Pipeline",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Slate100
                        )
                    }

                    Text(
                        text = "Submit self-improvement hurdles or protocol questions for our weekly breakdown video.",
                        fontSize = 12.sp,
                        color = Slate400,
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = amaQuestion,
                        onValueChange = { amaQuestion = it },
                        placeholder = { Text("What specific habit or mental barrier are you struggling with?", fontSize = 12.sp, color = Slate600) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Slate950,
                            unfocusedContainerColor = Slate950,
                            focusedBorderColor = VioletLounge,
                            unfocusedBorderColor = Slate700,
                            focusedTextColor = Slate100,
                            unfocusedTextColor = Slate100
                        ),
                        shape = RoundedCornerShape(10.dp),
                        minLines = 2,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ama_input_field")
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            if (amaQuestion.isNotBlank()) {
                                viewModel.createNewPost(
                                    content = "❓ AMA Question for Arvind: ${amaQuestion.trim()}",
                                    tag = "Question"
                                )
                                amaQuestion = ""
                                amaSubmitted = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = VioletLounge),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("submit_ama_button")
                    ) {
                        Text("Submit Question to Creator Pipeline", fontWeight = FontWeight.Bold)
                    }

                    if (amaSubmitted) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "✓ Question submitted & added to the #ask-me-anything channel!",
                            fontSize = 11.sp,
                            color = EmeraldGlow,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }
                }
            }
        }
    }
}
