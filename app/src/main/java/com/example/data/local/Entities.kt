package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "communities")
data class CommunityEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val iconName: String,
    val category: String,
    val membersCount: Int,
    val bannerGradientStart: Long,
    val bannerGradientEnd: Long,
    val isJoined: Boolean = false,
    val tags: String = ""
)

@Entity(tableName = "channels")
data class ChannelEntity(
    @PrimaryKey val id: String,
    val communityId: String,
    val name: String,
    val topic: String,
    val type: String, // "TEXT", "ANNOUNCEMENT", "PROTOCOL_LOGS", "VOICE_STAGE"
    val unreadCount: Int = 0
)

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val channelId: String,
    val communityId: String,
    val authorName: String,
    val authorRole: String, // "CREATOR", "MENTOR", "ALPHA_MEMBER", "MEMBER"
    val authorAvatar: String,
    val content: String,
    val timestamp: String,
    val tag: String, // "DailyWin", "ProtocolProof", "Question", "Reflection", "General"
    val likesCount: Int = 0,
    val commentsCount: Int = 0,
    val isLiked: Boolean = false,
    val isPinned: Boolean = false,
    val protocolBadge: String? = null
)

@Entity(tableName = "comments")
data class CommentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val postId: Long,
    val authorName: String,
    val authorAvatar: String,
    val authorRole: String,
    val content: String,
    val timestamp: String
)

@Entity(tableName = "protocols")
data class ProtocolEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subtitle: String,
    val durationDays: Int,
    val category: String, // "Dopamine & Focus", "Sleep & Circadian", "Mindset & Stoicism", "Physical Mastery"
    val difficulty: String, // "Beginner", "Intermediate", "Advanced", "Mastery"
    val scientificBasis: String,
    val neuroscienceSnippet: String,
    val iconName: String,
    val bannerStart: Long,
    val bannerEnd: Long,
    val totalParticipants: Int,
    val isEnrolled: Boolean = false,
    val currentDay: Int = 1,
    val completedDaysCount: Int = 0
)

@Entity(tableName = "protocol_steps")
data class ProtocolStepEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val protocolId: String,
    val dayNumber: Int,
    val stepTitle: String,
    val stepDescription: String,
    val stepDurationMinutes: Int = 0,
    val hasTimer: Boolean = false,
    val isCompleted: Boolean = false
)

@Entity(tableName = "daily_checkins")
data class DailyCheckInEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dateIso: String,
    val mood: String, // "Peak", "High", "Balanced", "Low", "Recovery"
    val energyScore: Int, // 1 to 10
    val deepWorkMinutes: Int,
    val completedHabitsCount: Int,
    val reflectionNotes: String,
    val dopamineScore: Int
)

@Entity(tableName = "creator_drops")
data class CreatorDropEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val durationText: String,
    val category: String,
    val notes: String,
    val date: String,
    val listensCount: Int,
    val isBookmarked: Boolean = false,
    val audioDurationSec: Int = 300
)

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: String = "user_main",
    val name: String,
    val handle: String,
    val avatarUrl: String,
    val streakDays: Int,
    val totalXp: Int,
    val level: Int,
    val currentTitle: String,
    val bio: String,
    val joinedCommunitiesCount: Int,
    val completedProtocolsCount: Int
)
