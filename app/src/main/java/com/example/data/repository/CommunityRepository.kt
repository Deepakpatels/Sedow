package com.example.data.repository

import com.example.data.local.ChannelEntity
import com.example.data.local.CommentEntity
import com.example.data.local.CommunityDao
import com.example.data.local.CommunityEntity
import com.example.data.local.CreatorDropDao
import com.example.data.local.CreatorDropEntity
import com.example.data.local.DailyCheckInEntity
import com.example.data.local.PostEntity
import com.example.data.local.ProtocolDao
import com.example.data.local.ProtocolEntity
import com.example.data.local.ProtocolStepEntity
import com.example.data.local.UserDao
import com.example.data.local.UserProfileEntity
import kotlinx.coroutines.flow.Flow

class CommunityRepository(
    private val communityDao: CommunityDao,
    private val protocolDao: ProtocolDao,
    private val userDao: UserDao,
    private val creatorDropDao: CreatorDropDao
) {
    // Communities & Channels
    val allCommunities: Flow<List<CommunityEntity>> = communityDao.getAllCommunities()

    fun getChannelsForCommunity(communityId: String): Flow<List<ChannelEntity>> =
        communityDao.getChannelsForCommunity(communityId)

    fun getPostsForChannel(channelId: String): Flow<List<PostEntity>> =
        communityDao.getPostsForChannel(channelId)

    fun getPostsForCommunity(communityId: String): Flow<List<PostEntity>> =
        communityDao.getPostsForCommunity(communityId)

    fun getCommentsForPost(postId: Long): Flow<List<CommentEntity>> =
        communityDao.getCommentsForPost(postId)

    suspend fun toggleCommunityJoin(communityId: String, isJoined: Boolean) =
        communityDao.toggleCommunityJoin(communityId, isJoined)

    suspend fun createPost(post: PostEntity): Long =
        communityDao.insertPost(post)

    suspend fun togglePostLike(postId: Long, isLiked: Boolean) =
        communityDao.togglePostLike(postId, isLiked)

    suspend fun addComment(comment: CommentEntity) {
        communityDao.insertComment(comment)
        communityDao.incrementPostCommentCount(comment.postId)
    }

    // Protocols
    val allProtocols: Flow<List<ProtocolEntity>> = protocolDao.getAllProtocols()

    fun getProtocolById(protocolId: String): Flow<ProtocolEntity?> =
        protocolDao.getProtocolById(protocolId)

    fun getStepsForDay(protocolId: String, dayNumber: Int): Flow<List<ProtocolStepEntity>> =
        protocolDao.getStepsForDay(protocolId, dayNumber)

    fun getAllStepsForProtocol(protocolId: String): Flow<List<ProtocolStepEntity>> =
        protocolDao.getAllStepsForProtocol(protocolId)

    suspend fun setProtocolEnrollment(protocolId: String, enrolled: Boolean) =
        protocolDao.setProtocolEnrollment(protocolId, enrolled)

    suspend fun setStepCompleted(stepId: Long, isCompleted: Boolean, xpGain: Int = 50) {
        protocolDao.setStepCompleted(stepId, isCompleted)
        if (isCompleted) {
            userDao.addXpAndStreak(xpDelta = xpGain, streakDelta = 0)
        }
    }

    suspend fun advanceProtocolDay(protocolId: String) {
        protocolDao.advanceProtocolDay(protocolId)
        userDao.addXpAndStreak(xpDelta = 100, streakDelta = 1)
    }

    // User Profile & Daily Check-Ins
    val userProfile: Flow<UserProfileEntity?> = userDao.getUserProfile()
    val allCheckIns: Flow<List<DailyCheckInEntity>> = userDao.getAllCheckIns()

    suspend fun recordCheckIn(checkIn: DailyCheckInEntity) {
        userDao.insertCheckIn(checkIn)
        userDao.addXpAndStreak(xpDelta = 75, streakDelta = 1)
    }

    // Creator Audio Drops
    val creatorDrops: Flow<List<CreatorDropEntity>> = creatorDropDao.getAllCreatorDrops()

    suspend fun toggleBookmarkDrop(dropId: String) =
        creatorDropDao.toggleBookmark(dropId)

    suspend fun incrementDropListen(dropId: String) =
        creatorDropDao.incrementListen(dropId)
}
