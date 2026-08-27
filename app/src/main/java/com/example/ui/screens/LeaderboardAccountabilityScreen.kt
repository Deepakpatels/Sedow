package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

data class LeaderboardMember(
    val rank: Int,
    val name: String,
    val handle: String,
    val streakDays: Int,
    val xp: Int,
    val activeProtocol: String,
    val badge: String
)

@Composable
fun LeaderboardAccountabilityScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val topMembers = listOf(
        LeaderboardMember(1, "Vikram Singhania", "@vikram_s", 28, 4850, "21-Day Dopamine Reset", "Master of Self 👑"),
        LeaderboardMember(2, "Alex Vance (You)", "@alex_vance", 14, 2850, "21-Day Dopamine Reset", "Protocol Disciple ⚡"),
        LeaderboardMember(3, "Dev Malhotra", "@dev_m", 14, 2720, "Circadian Solar Stack", "Habit Architect 🛡️"),
        LeaderboardMember(4, "Ananya Sharma", "@ananya_s", 12, 2410, "NSDR Sleep Protocol", "Biohacker 🌟"),
        LeaderboardMember(5, "Rohit Patel", "@rohit_p", 11, 2190, "Ultradian 90m Sprints", "Deep Work Monk 🎯"),
        LeaderboardMember(6, "Karan Verma", "@karan_v", 9, 1850, "Stoic Cognitive Audit", "Mindset Novice 🧘")
    )

    LazyColumn(
        contentPadding = PaddingValues(bottom = 90.dp),
        modifier = modifier
            .fillMaxSize()
            .background(Slate950)
            .testTag("accountability_screen")
    ) {
        // Top Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Text(
                    text = "COMMUNITY ACCOUNTABILITY",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = AmberFire,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "Leaderboard & Peer Circles",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Slate100
                )
            }
        }

        // Community Collective Challenge Hero
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Slate900),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .border(1.dp, IndigoPrimary.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    IndigoDark.copy(alpha = 0.4f),
                                    Slate900
                                )
                            )
                        )
                        .padding(16.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Group,
                                contentDescription = null,
                                tint = CyanAccent,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "COLLECTIVE AUGUST CHALLENGE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = CyanGlow,
                                letterSpacing = 0.5.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "5,000 Hours of Shared Deep Work",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Slate100
                        )

                        Text(
                            text = "3,890 hours logged by the Ascend community so far (78% achieved)",
                            fontSize = 12.sp,
                            color = Slate300,
                            modifier = Modifier.padding(top = 2.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        LinearProgressIndicator(
                            progress = { 0.78f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = CyanAccent,
                            trackColor = Slate800
                        )
                    }
                }
            }
        }

        // Top 3 Podium Highlights
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "Weekly Discipline Ranks",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate100
                )
                Text(
                    text = "Ranked by streak consistency & protocol completions",
                    fontSize = 12.sp,
                    color = Slate400,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        items(topMembers, key = { it.handle }) { member ->
            val isCurrentUser = member.handle == "@alex_vance"
            val medal = when (member.rank) {
                1 -> "🥇"
                2 -> "🥈"
                3 -> "🥉"
                else -> "#${member.rank}"
            }

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isCurrentUser) IndigoDark.copy(alpha = 0.3f) else Slate900
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .border(
                        1.dp,
                        if (isCurrentUser) IndigoPrimary else Slate800,
                        RoundedCornerShape(12.dp)
                    )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(12.dp)
                ) {
                    Text(
                        text = medal,
                        fontSize = if (member.rank <= 3) 20.sp else 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (member.rank <= 3) AmberFire else Slate400,
                        modifier = Modifier.width(32.dp)
                    )

                    // Avatar
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(if (isCurrentUser) IndigoPrimary else Slate800)
                    ) {
                        Text(
                            text = member.name.take(1),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = member.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = if (isCurrentUser) IndigoLight else Slate100
                            )
                        }
                        Text(
                            text = "${member.activeProtocol} • ${member.badge}",
                            fontSize = 11.sp,
                            color = Slate400
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = "Streak",
                                tint = AmberFire,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = "${member.streakDays}d",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = AmberFire
                            )
                        }
                        Text(
                            text = "${member.xp} XP",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = CyanGlow
                        )
                    }
                }
            }
        }
    }
}
