package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CommunityDao {
    @Query("SELECT * FROM communities ORDER BY membersCount DESC")
    fun getAllCommunities(): Flow<List<CommunityEntity>>

    @Query("SELECT * FROM communities WHERE id = :id")
    suspend fun getCommunityById(id: String): CommunityEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCommunities(communities: List<CommunityEntity>)

    @Update
    suspend fun updateCommunity(community: CommunityEntity)

    @Query("UPDATE communities SET isJoined = :isJoined, membersCount = membersCount + CASE WHEN :isJoined THEN 1 ELSE -1 END WHERE id = :id")
    suspend fun toggleCommunityJoin(id: String, isJoined: Boolean)

    // Channels
    @Query("SELECT * FROM channels WHERE communityId = :communityId")
    fun getChannelsForCommunity(communityId: String): Flow<List<ChannelEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChannels(channels: List<ChannelEntity>)

    // Posts
    @Query("SELECT * FROM posts WHERE channelId = :channelId ORDER BY isPinned DESC, id DESC")
    fun getPostsForChannel(channelId: String): Flow<List<PostEntity>>

    @Query("SELECT * FROM posts WHERE communityId = :communityId ORDER BY id DESC")
    fun getPostsForCommunity(communityId: String): Flow<List<PostEntity>>

    @Query("SELECT * FROM posts ORDER BY id DESC")
    fun getAllPosts(): Flow<List<PostEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPost(post: PostEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPosts(posts: List<PostEntity>)

    @Query("UPDATE posts SET isLiked = :isLiked, likesCount = likesCount + CASE WHEN :isLiked THEN 1 ELSE -1 END WHERE id = :postId")
    suspend fun togglePostLike(postId: Long, isLiked: Boolean)

    // Comments
    @Query("SELECT * FROM comments WHERE postId = :postId ORDER BY id ASC")
    fun getCommentsForPost(postId: Long): Flow<List<CommentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComment(comment: CommentEntity)

    @Query("UPDATE posts SET commentsCount = commentsCount + 1 WHERE id = :postId")
    suspend fun incrementPostCommentCount(postId: Long)
}

@Dao
interface ProtocolDao {
    @Query("SELECT * FROM protocols ORDER BY isEnrolled DESC, totalParticipants DESC")
    fun getAllProtocols(): Flow<List<ProtocolEntity>>

    @Query("SELECT * FROM protocols WHERE id = :id")
    fun getProtocolById(id: String): Flow<ProtocolEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProtocols(protocols: List<ProtocolEntity>)

    @Update
    suspend fun updateProtocol(protocol: ProtocolEntity)

    @Query("UPDATE protocols SET isEnrolled = :enrolled WHERE id = :protocolId")
    suspend fun setProtocolEnrollment(protocolId: String, enrolled: Boolean)

    @Query("UPDATE protocols SET completedDaysCount = completedDaysCount + 1, currentDay = MIN(currentDay + 1, durationDays) WHERE id = :protocolId")
    suspend fun advanceProtocolDay(protocolId: String)

    // Protocol Steps
    @Query("SELECT * FROM protocol_steps WHERE protocolId = :protocolId AND dayNumber = :dayNumber")
    fun getStepsForDay(protocolId: String, dayNumber: Int): Flow<List<ProtocolStepEntity>>

    @Query("SELECT * FROM protocol_steps WHERE protocolId = :protocolId")
    fun getAllStepsForProtocol(protocolId: String): Flow<List<ProtocolStepEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProtocolSteps(steps: List<ProtocolStepEntity>)

    @Query("UPDATE protocol_steps SET isCompleted = :isCompleted WHERE id = :stepId")
    suspend fun setStepCompleted(stepId: Long, isCompleted: Boolean)
}

@Dao
interface UserDao {
    @Query("SELECT * FROM user_profile WHERE id = 'user_main'")
    fun getUserProfile(): Flow<UserProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserProfile(profile: UserProfileEntity)

    @Query("UPDATE user_profile SET streakDays = streakDays + :streakDelta, totalXp = totalXp + :xpDelta WHERE id = 'user_main'")
    suspend fun addXpAndStreak(xpDelta: Int, streakDelta: Int)

    // Daily CheckIns
    @Query("SELECT * FROM daily_checkins ORDER BY id DESC")
    fun getAllCheckIns(): Flow<List<DailyCheckInEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCheckIn(checkIn: DailyCheckInEntity)
}

@Dao
interface CreatorDropDao {
    @Query("SELECT * FROM creator_drops ORDER BY id DESC")
    fun getAllCreatorDrops(): Flow<List<CreatorDropEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCreatorDrops(drops: List<CreatorDropEntity>)

    @Query("UPDATE creator_drops SET isBookmarked = NOT isBookmarked WHERE id = :id")
    suspend fun toggleBookmark(id: String)

    @Query("UPDATE creator_drops SET listensCount = listensCount + 1 WHERE id = :id")
    suspend fun incrementListen(id: String)
}
