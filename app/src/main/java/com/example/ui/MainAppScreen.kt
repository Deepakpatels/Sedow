package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Headphones
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.AudioPlayerFloatingBar
import com.example.ui.screens.CommunityHubScreen
import com.example.ui.screens.CreatorLoungeScreen
import com.example.ui.screens.DailyRitualProgressScreen
import com.example.ui.screens.LeaderboardAccountabilityScreen
import com.example.ui.screens.ScienceProtocolsScreen
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.IndigoLight
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate850
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.ui.theme.VioletLounge
import com.example.ui.viewmodel.AppTab
import com.example.ui.viewmodel.MainViewModel

@Composable
fun MainAppScreen(viewModel: MainViewModel) {
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val audioState by viewModel.audioPlayerState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        containerColor = Slate950,
        bottomBar = {
            Column(modifier = Modifier.background(Slate950)) {
                // Floating Audio Player if a creator drop is active
                if (audioState.activeDrop != null) {
                    AudioPlayerFloatingBar(
                        audioState = audioState,
                        onTogglePlayPause = { viewModel.toggleAudioPlayPause() },
                        onClosePlayer = { /* optional close */ }
                    )
                }

                // M3 Bottom Navigation Bar
                NavigationBar(
                    containerColor = Slate900,
                    tonalElevation = 8.dp,
                    modifier = Modifier.testTag("bottom_nav_bar")
                ) {
                    NavigationBarItem(
                        selected = currentTab == AppTab.COMMUNITY_HUBS,
                        onClick = { viewModel.selectTab(AppTab.COMMUNITY_HUBS) },
                        icon = {
                            Icon(
                                imageVector = if (currentTab == AppTab.COMMUNITY_HUBS) Icons.Filled.ChatBubble else Icons.Outlined.ChatBubbleOutline,
                                contentDescription = "Hubs & Chat"
                            )
                        },
                        label = { Text("Hubs", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = IndigoPrimary,
                            selectedTextColor = IndigoLight,
                            unselectedIconColor = Slate400,
                            unselectedTextColor = Slate400,
                            indicatorColor = IndigoPrimary.copy(alpha = 0.2f)
                        ),
                        modifier = Modifier.testTag("nav_item_hubs")
                    )

                    NavigationBarItem(
                        selected = currentTab == AppTab.SCIENCE_PROTOCOLS,
                        onClick = { viewModel.selectTab(AppTab.SCIENCE_PROTOCOLS) },
                        icon = {
                            Icon(
                                imageVector = if (currentTab == AppTab.SCIENCE_PROTOCOLS) Icons.Filled.Psychology else Icons.Outlined.Psychology,
                                contentDescription = "Science Protocols"
                            )
                        },
                        label = { Text("Protocols", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = CyanAccent,
                            selectedTextColor = CyanAccent,
                            unselectedIconColor = Slate400,
                            unselectedTextColor = Slate400,
                            indicatorColor = CyanAccent.copy(alpha = 0.2f)
                        ),
                        modifier = Modifier.testTag("nav_item_protocols")
                    )

                    NavigationBarItem(
                        selected = currentTab == AppTab.DAILY_RITUALS,
                        onClick = { viewModel.selectTab(AppTab.DAILY_RITUALS) },
                        icon = {
                            Icon(
                                imageVector = if (currentTab == AppTab.DAILY_RITUALS) Icons.Filled.LocalFireDepartment else Icons.Outlined.LocalFireDepartment,
                                contentDescription = "Daily Rituals"
                            )
                        },
                        label = { Text("Rituals", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = EmeraldGlow,
                            selectedTextColor = EmeraldGlow,
                            unselectedIconColor = Slate400,
                            unselectedTextColor = Slate400,
                            indicatorColor = EmeraldGlow.copy(alpha = 0.2f)
                        ),
                        modifier = Modifier.testTag("nav_item_rituals")
                    )

                    NavigationBarItem(
                        selected = currentTab == AppTab.CREATOR_LOUNGE,
                        onClick = { viewModel.selectTab(AppTab.CREATOR_LOUNGE) },
                        icon = {
                            Icon(
                                imageVector = if (currentTab == AppTab.CREATOR_LOUNGE) Icons.Filled.Headphones else Icons.Outlined.Headphones,
                                contentDescription = "Creator Lounge"
                            )
                        },
                        label = { Text("Masterclass", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = VioletLounge,
                            selectedTextColor = VioletLounge,
                            unselectedIconColor = Slate400,
                            unselectedTextColor = Slate400,
                            indicatorColor = VioletLounge.copy(alpha = 0.2f)
                        ),
                        modifier = Modifier.testTag("nav_item_creator")
                    )

                    NavigationBarItem(
                        selected = currentTab == AppTab.ACCOUNTABILITY,
                        onClick = { viewModel.selectTab(AppTab.ACCOUNTABILITY) },
                        icon = {
                            Icon(
                                imageVector = if (currentTab == AppTab.ACCOUNTABILITY) Icons.Filled.EmojiEvents else Icons.Outlined.EmojiEvents,
                                contentDescription = "Leaderboard"
                            )
                        },
                        label = { Text("Ranks", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = IndigoLight,
                            selectedTextColor = IndigoLight,
                            unselectedIconColor = Slate400,
                            unselectedTextColor = Slate400,
                            indicatorColor = IndigoPrimary.copy(alpha = 0.2f)
                        ),
                        modifier = Modifier.testTag("nav_item_ranks")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                AppTab.COMMUNITY_HUBS -> CommunityHubScreen(viewModel = viewModel)
                AppTab.SCIENCE_PROTOCOLS -> ScienceProtocolsScreen(viewModel = viewModel)
                AppTab.DAILY_RITUALS -> DailyRitualProgressScreen(viewModel = viewModel)
                AppTab.CREATOR_LOUNGE -> CreatorLoungeScreen(viewModel = viewModel)
                AppTab.ACCOUNTABILITY -> LeaderboardAccountabilityScreen(viewModel = viewModel)
            }
        }
    }
}
