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
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.ChannelEntity
import com.example.data.local.CommunityEntity
import com.example.ui.components.CommentsBottomSheet
import com.example.ui.components.CommunityPostCard
import com.example.ui.components.ServerSquircleIcon
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.CyanGlow
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.IndigoDark
import com.example.ui.theme.IndigoLight
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.ServerBarBackground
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
fun CommunityHubScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val communities by viewModel.allCommunities.collectAsStateWithLifecycle()
    val selectedCommId by viewModel.selectedCommunityId.collectAsStateWithLifecycle()
    val channels by viewModel.activeChannels.collectAsStateWithLifecycle()
    val selectedChannelId by viewModel.selectedChannelId.collectAsStateWithLifecycle()
    val posts by viewModel.activeChannelPosts.collectAsStateWithLifecycle()
    val activePostForComments by viewModel.activePostForComments.collectAsStateWithLifecycle()
    val comments by viewModel.postComments.collectAsStateWithLifecycle()

    val currentCommunity = communities.find { it.id == selectedCommId } ?: communities.firstOrNull()
    val currentChannel = channels.find { it.id == selectedChannelId } ?: channels.firstOrNull()

    var showCreatePostDialog by remember { mutableStateOf(false) }
    var showChannelDrawer by remember { mutableStateOf(false) }

    Row(modifier = modifier.fillMaxSize().background(Slate950)) {
        // -------------------------------------------------------------
        // Discord Left Server / Hub Rail
        // -------------------------------------------------------------
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(68.dp)
                .fillMaxHeight()
                .background(ServerBarBackground)
                .padding(vertical = 12.dp)
        ) {
            // Ascend Logo Top Pill
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Brush.linearGradient(listOf(IndigoPrimary, VioletLounge)))
            ) {
                Text("⚡", fontSize = 22.sp)
            }

            Spacer(modifier = Modifier.height(10.dp))
            Box(modifier = Modifier.width(32.dp).height(2.dp).background(Slate800))
            Spacer(modifier = Modifier.height(8.dp))

            // Community Squircles List
            LazyColumn(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(communities, key = { it.id }) { comm ->
                    ServerSquircleIcon(
                        community = comm,
                        isSelected = comm.id == selectedCommId,
                        onClick = {
                            viewModel.selectCommunity(comm.id)
                            // auto select first channel if any
                            val firstChan = channels.firstOrNull { it.communityId == comm.id }
                            if (firstChan != null) viewModel.selectChannel(firstChan.id)
                        }
                    )
                }
            }
        }

        // -------------------------------------------------------------
        // Main Community / Channel & Feed View
        // -------------------------------------------------------------
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(Slate950)
        ) {
            // Community Header & Channel Switcher
            currentCommunity?.let { comm ->
                CommunityTopHeader(
                    community = comm,
                    activeChannel = currentChannel,
                    isJoined = comm.isJoined,
                    onJoinToggle = { viewModel.toggleCommunityJoin(comm) },
                    onChannelListToggle = { showChannelDrawer = !showChannelDrawer }
                )
            }

            // Channel Drawer (Expandable pill row or list)
            AnimatedVisibility(visible = showChannelDrawer || channels.isNotEmpty()) {
                ChannelSelectorRow(
                    channels = channels,
                    selectedChannelId = selectedChannelId,
                    onSelectChannel = { channelId ->
                        viewModel.selectChannel(channelId)
                        showChannelDrawer = false
                    }
                )
            }

            // Live Voice Stage Banner (if voice stage selected)
            if (currentChannel?.type == "VOICE_STAGE") {
                LiveVoiceStageCard(channel = currentChannel)
            }

            // Posts Stream
            Box(modifier = Modifier.weight(1f)) {
                if (posts.isEmpty()) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChatBubbleOutline,
                            contentDescription = null,
                            tint = Slate600,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Welcome to #${currentChannel?.name ?: "channel"}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Slate100
                        )
                        Text(
                            text = currentChannel?.topic ?: "Start the discussion or log your science protocol proof!",
                            fontSize = 13.sp,
                            color = Slate400,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { showCreatePostDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = IndigoPrimary)
                        ) {
                            Text("Create First Post")
                        }
                    }
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(top = 8.dp, bottom = 80.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(posts, key = { it.id }) { post ->
                            CommunityPostCard(
                                post = post,
                                onLikeClick = { viewModel.toggleLikePost(post) },
                                onCommentClick = { viewModel.openCommentsForPost(post) }
                            )
                        }
                    }
                }

                // Floating Action Button to Create Post
                FloatingActionButton(
                    onClick = { showCreatePostDialog = true },
                    containerColor = IndigoPrimary,
                    contentColor = Color.White,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                        .testTag("create_post_fab")
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Create Post")
                }
            }
        }
    }

    // Comments Sheet
    activePostForComments?.let { post ->
        CommentsBottomSheet(
            post = post,
            comments = comments,
            onDismiss = { viewModel.closeComments() },
            onSendComment = { commentText ->
                viewModel.addCommentToActivePost(commentText)
            }
        )
    }

    // Create Post Dialog
    if (showCreatePostDialog) {
        CreatePostDialog(
            activeChannelName = currentChannel?.name ?: "general",
            onDismiss = { showCreatePostDialog = false },
            onSubmit = { content, tag, badge ->
                viewModel.createNewPost(content, tag, badge)
                showCreatePostDialog = false
            }
        )
    }
}

// -------------------------------------------------------------
// Top Header with Community Name & Channel Dropdown
// -------------------------------------------------------------
@Composable
fun CommunityTopHeader(
    community: CommunityEntity,
    activeChannel: ChannelEntity?,
    isJoined: Boolean,
    onJoinToggle: () -> Unit,
    onChannelListToggle: () -> Unit
) {
    Surface(
        color = Slate900,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = community.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Slate100,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "#${activeChannel?.name ?: "general"}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = CyanGlow
                        )
                        Text(
                            text = "• ${community.membersCount} members",
                            fontSize = 11.sp,
                            color = Slate400
                        )
                    }
                }

                // Join/Joined Button
                Button(
                    onClick = onJoinToggle,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isJoined) Slate800 else IndigoPrimary
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.testTag("join_community_button")
                ) {
                    Text(
                        text = if (isJoined) "Joined ✓" else "Join Space",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isJoined) EmeraldGlow else Color.White
                    )
                }
            }
        }
    }
}

// -------------------------------------------------------------
// Horizontal Channel Selector Bar (Discord/Mighty Style)
// -------------------------------------------------------------
@Composable
fun ChannelSelectorRow(
    channels: List<ChannelEntity>,
    selectedChannelId: String?,
    onSelectChannel: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .background(Slate900.copy(alpha = 0.6f))
            .border(1.dp, Slate850)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        items(channels, key = { it.id }) { channel ->
            val isSelected = channel.id == selectedChannelId
            val channelIcon = when (channel.type) {
                "ANNOUNCEMENT" -> Icons.Default.Campaign
                "PROTOCOL_LOGS" -> Icons.Default.CheckCircle
                "VOICE_STAGE" -> Icons.Default.Mic
                else -> Icons.Default.Tag
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isSelected) Slate800 else Color.Transparent)
                    .clickable { onSelectChannel(channel.id) }
                    .padding(horizontal = 10.dp, vertical = 7.dp)
                    .testTag("channel_item_${channel.id}")
            ) {
                Icon(
                    imageVector = channelIcon,
                    contentDescription = null,
                    tint = if (isSelected) CyanGlow else Slate400,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = channel.name,
                    fontSize = 13.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    color = if (isSelected) Slate100 else Slate300,
                    modifier = Modifier.weight(1f)
                )

                if (channel.unreadCount > 0) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(IndigoPrimary)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "${channel.unreadCount}",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------
// Live Voice Stage Banner
// -------------------------------------------------------------
@Composable
fun LiveVoiceStageCard(channel: ChannelEntity) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Slate900),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .border(1.dp, VioletLounge.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(VioletLounge.copy(alpha = 0.2f))
            ) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Voice Stage",
                    tint = VioletLounge,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Live Stage: 90/20 Focus & Reflection Room",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = Slate100
                )
                Text(
                    text = "12 members actively focusing together",
                    fontSize = 11.sp,
                    color = EmeraldGlow
                )
            }

            Button(
                onClick = { /* Simulated Voice Connection */ },
                colors = ButtonDefaults.buttonColors(containerColor = VioletLounge),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text("Join Stage", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// -------------------------------------------------------------
// Create Post Modal Dialog
// -------------------------------------------------------------
@Composable
fun CreatePostDialog(
    activeChannelName: String,
    onDismiss: () -> Unit,
    onSubmit: (content: String, tag: String, badge: String?) -> Unit
) {
    var content by remember { mutableStateOf("") }
    var selectedTag by remember { mutableStateOf("DailyWin") }
    var includeBadge by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Slate900),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Slate800, RoundedCornerShape(16.dp))
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Post in #$activeChannelName",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Slate100
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Tag selection
                Text("Select Tag / Category:", fontSize = 11.sp, color = Slate400)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    listOf("DailyWin", "ProtocolProof", "Question", "Reflection").forEach { tag ->
                        val isSelected = selectedTag == tag
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (isSelected) IndigoPrimary else Slate800)
                                .clickable { selectedTag = tag }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "#$tag",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isSelected) Color.White else Slate300
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    placeholder = {
                        Text(
                            "Share your progress, insights, question, or proof of protocol completion...",
                            fontSize = 13.sp,
                            color = Slate600
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Slate950,
                        unfocusedContainerColor = Slate950,
                        focusedBorderColor = IndigoPrimary,
                        unfocusedBorderColor = Slate700,
                        focusedTextColor = Slate100,
                        unfocusedTextColor = Slate100
                    ),
                    shape = RoundedCornerShape(10.dp),
                    minLines = 4,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("create_post_input")
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Protocol badge toggle
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (includeBadge) EmeraldSuccess.copy(alpha = 0.15f) else Slate850)
                        .clickable { includeBadge = !includeBadge }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = if (includeBadge) EmeraldGlow else Slate400,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Attach Protocol Badge: 'Dopamine Reset Day 5'",
                        fontSize = 11.sp,
                        color = if (includeBadge) EmeraldGlow else Slate300
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel", color = Slate400)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (content.isNotBlank()) {
                                onSubmit(
                                    content.trim(),
                                    selectedTag,
                                    if (includeBadge) "21-Day Dopamine Reset (Day 5)" else null
                                )
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = IndigoPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("publish_post_button")
                    ) {
                        Text("Publish Post")
                    }
                }
            }
        }
    }
}
