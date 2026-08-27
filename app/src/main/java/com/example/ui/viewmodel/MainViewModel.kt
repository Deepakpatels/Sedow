package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.ChannelEntity
import com.example.data.local.CommentEntity
import com.example.data.local.CommunityEntity
import com.example.data.local.CreatorDropEntity
import com.example.data.local.DailyCheckInEntity
import com.example.data.local.PostEntity
import com.example.data.local.ProtocolEntity
import com.example.data.local.ProtocolStepEntity
import com.example.data.local.UserProfileEntity
import com.example.data.repository.CommunityRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppTab {
    COMMUNITY_HUBS,
    SCIENCE_PROTOCOLS,
    DAILY_RITUALS,
    CREATOR_LOUNGE,
    ACCOUNTABILITY
}

data class FocusTimerState(
    val isRunning: Boolean = false,
    val totalSeconds: Int = 90 * 60, // 90 min default
    val remainingSeconds: Int = 90 * 60,
    val title: String = "Ultradian 90-Min Focus Sprint",
    val soundscape: String = "40Hz Gamma Binaural",
    val isCompleted: Boolean = false
)

data class AudioPlayerState(
    val activeDrop: CreatorDropEntity? = null,
    val isPlaying: Boolean = false,
    val currentPositionSec: Int = 0,
    val totalDurationSec: Int = 300
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CommunityRepository

    init {
        val database = AppDatabase.getDatabase(application, viewModelScope)
        repository = CommunityRepository(
            communityDao = database.communityDao(),
            protocolDao = database.protocolDao(),
            userDao = database.userDao(),
            creatorDropDao = database.creatorDropDao()
        )
    }

    // Active Navigation
    private val _currentTab = MutableStateFlow(AppTab.COMMUNITY_HUBS)
    val currentTab: StateFlow<AppTab> = _currentTab.asStateFlow()

    fun selectTab(tab: AppTab) {
        _currentTab.value = tab
    }

    // Communities and Selection
    val allCommunities: StateFlow<List<CommunityEntity>> = repository.allCommunities
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedCommunityId = MutableStateFlow<String?>("comm_mindset")
    val selectedCommunityId: StateFlow<String?> = _selectedCommunityId.asStateFlow()

    private val _selectedChannelId = MutableStateFlow<String?>("chan_mind_wins")
    val selectedChannelId: StateFlow<String?> = _selectedChannelId.asStateFlow()

    // Channels for active community
    val activeChannels: StateFlow<List<ChannelEntity>> = _selectedCommunityId
        .flatMapLatest { commId ->
            if (commId != null) repository.getChannelsForCommunity(commId)
            else flowOf(emptyList())
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Posts for active channel
    val activeChannelPosts: StateFlow<List<PostEntity>> = _selectedChannelId
        .flatMapLatest { channelId ->
            if (channelId != null) repository.getPostsForChannel(channelId)
            else flowOf(emptyList())
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Selected Post for Comments sheet
    private val _activePostForComments = MutableStateFlow<PostEntity?>(null)
    val activePostForComments: StateFlow<PostEntity?> = _activePostForComments.asStateFlow()

    val postComments: StateFlow<List<CommentEntity>> = _activePostForComments
        .flatMapLatest { post ->
            if (post != null) repository.getCommentsForPost(post.id)
            else flowOf(emptyList())
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Protocols
    val allProtocols: StateFlow<List<ProtocolEntity>> = repository.allProtocols
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedProtocolId = MutableStateFlow<String?>("proto_dopamine")
    val selectedProtocolId: StateFlow<String?> = _selectedProtocolId.asStateFlow()

    val activeProtocolSteps: StateFlow<List<ProtocolStepEntity>> = _selectedProtocolId
        .flatMapLatest { protoId ->
            if (protoId != null) repository.getAllStepsForProtocol(protoId)
            else flowOf(emptyList())
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // User Profile & Check-ins
    val userProfile: StateFlow<UserProfileEntity?> = repository.userProfile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val allCheckIns: StateFlow<List<DailyCheckInEntity>> = repository.allCheckIns
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Creator Audio Drops
    val creatorDrops: StateFlow<List<CreatorDropEntity>> = repository.creatorDrops
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Search query in Community
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // Interactive Focus Timer State
    private val _focusTimerState = MutableStateFlow(FocusTimerState())
    val focusTimerState: StateFlow<FocusTimerState> = _focusTimerState.asStateFlow()
    private var timerJob: Job? = null

    // Audio Player State
    private val _audioPlayerState = MutableStateFlow(AudioPlayerState())
    val audioPlayerState: StateFlow<AudioPlayerState> = _audioPlayerState.asStateFlow()
    private var audioJob: Job? = null

    // User Actions
    fun selectCommunity(communityId: String) {
        _selectedCommunityId.value = communityId
    }

    fun selectChannel(channelId: String) {
        _selectedChannelId.value = channelId
    }

    fun selectProtocol(protocolId: String) {
        _selectedProtocolId.value = protocolId
    }

    fun openCommentsForPost(post: PostEntity) {
        _activePostForComments.value = post
    }

    fun closeComments() {
        _activePostForComments.value = null
    }

    fun toggleCommunityJoin(community: CommunityEntity) {
        viewModelScope.launch {
            repository.toggleCommunityJoin(community.id, !community.isJoined)
        }
    }

    fun toggleLikePost(post: PostEntity) {
        viewModelScope.launch {
            repository.togglePostLike(post.id, !post.isLiked)
        }
    }

    fun createNewPost(
        content: String,
        tag: String,
        badge: String? = null
    ) {
        val currentChannel = _selectedChannelId.value ?: "chan_mind_wins"
        val currentComm = _selectedCommunityId.value ?: "comm_mindset"
        val profile = userProfile.value

        viewModelScope.launch {
            val newPost = PostEntity(
                channelId = currentChannel,
                communityId = currentComm,
                authorName = profile?.name ?: "Alex Vance",
                authorRole = "MEMBER",
                authorAvatar = profile?.avatarUrl ?: "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=150",
                content = content,
                timestamp = "Just now",
                tag = tag,
                likesCount = 0,
                commentsCount = 0,
                isLiked = false,
                isPinned = false,
                protocolBadge = badge
            )
            repository.createPost(newPost)
        }
    }

    fun addCommentToActivePost(content: String) {
        val activePost = _activePostForComments.value ?: return
        val profile = userProfile.value

        viewModelScope.launch {
            val comment = CommentEntity(
                postId = activePost.id,
                authorName = profile?.name ?: "Alex Vance",
                authorAvatar = profile?.avatarUrl ?: "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=150",
                authorRole = "MEMBER",
                content = content,
                timestamp = "Just now"
            )
            repository.addComment(comment)
        }
    }

    fun toggleProtocolEnrollment(protocolId: String, currentStatus: Boolean) {
        viewModelScope.launch {
            repository.setProtocolEnrollment(protocolId, !currentStatus)
        }
    }

    fun toggleStepCompletion(step: ProtocolStepEntity) {
        viewModelScope.launch {
            repository.setStepCompleted(step.id, !step.isCompleted, xpGain = 50)
        }
    }

    fun advanceProtocolDay(protocolId: String) {
        viewModelScope.launch {
            repository.advanceProtocolDay(protocolId)
        }
    }

    fun submitDailyCheckIn(
        mood: String,
        energy: Int,
        deepWorkMins: Int,
        habitsCount: Int,
        notes: String
    ) {
        viewModelScope.launch {
            val checkIn = DailyCheckInEntity(
                dateIso = "2026-08-26",
                mood = mood,
                energyScore = energy,
                deepWorkMinutes = deepWorkMins,
                completedHabitsCount = habitsCount,
                reflectionNotes = notes,
                dopamineScore = (energy * 10).coerceAtMost(100)
            )
            repository.recordCheckIn(checkIn)
        }
    }

    // Timer Controls
    fun startFocusTimer(minutes: Int = 90, title: String = "Ultradian Focus Sprint", soundscape: String = "40Hz Gamma Binaural") {
        timerJob?.cancel()
        val totalSecs = minutes * 60
        _focusTimerState.value = FocusTimerState(
            isRunning = true,
            totalSeconds = totalSecs,
            remainingSeconds = totalSecs,
            title = title,
            soundscape = soundscape,
            isCompleted = false
        )
        timerJob = viewModelScope.launch {
            while (_focusTimerState.value.remainingSeconds > 0 && _focusTimerState.value.isRunning) {
                delay(1000)
                val current = _focusTimerState.value
                if (current.isRunning) {
                    val next = current.remainingSeconds - 1
                    if (next <= 0) {
                        _focusTimerState.value = current.copy(remainingSeconds = 0, isRunning = false, isCompleted = true)
                    } else {
                        _focusTimerState.value = current.copy(remainingSeconds = next)
                    }
                }
            }
        }
    }

    fun toggleTimerPause() {
        val current = _focusTimerState.value
        _focusTimerState.value = current.copy(isRunning = !current.isRunning)
    }

    fun stopTimer() {
        timerJob?.cancel()
        _focusTimerState.value = _focusTimerState.value.copy(isRunning = false)
    }

    fun changeSoundscape(soundscape: String) {
        _focusTimerState.value = _focusTimerState.value.copy(soundscape = soundscape)
    }

    // Audio Masterclass Player Controls
    fun playCreatorDrop(drop: CreatorDropEntity) {
        audioJob?.cancel()
        val isSame = _audioPlayerState.value.activeDrop?.id == drop.id
        if (isSame && _audioPlayerState.value.isPlaying) {
            // pause
            _audioPlayerState.value = _audioPlayerState.value.copy(isPlaying = false)
            return
        }

        viewModelScope.launch {
            repository.incrementDropListen(drop.id)
        }

        _audioPlayerState.value = AudioPlayerState(
            activeDrop = drop,
            isPlaying = true,
            currentPositionSec = if (isSame) _audioPlayerState.value.currentPositionSec else 0,
            totalDurationSec = drop.audioDurationSec
        )

        audioJob = viewModelScope.launch {
            while (_audioPlayerState.value.isPlaying && _audioPlayerState.value.currentPositionSec < _audioPlayerState.value.totalDurationSec) {
                delay(1000)
                val current = _audioPlayerState.value
                if (current.isPlaying) {
                    val next = current.currentPositionSec + 1
                    if (next >= current.totalDurationSec) {
                        _audioPlayerState.value = current.copy(isPlaying = false, currentPositionSec = 0)
                    } else {
                        _audioPlayerState.value = current.copy(currentPositionSec = next)
                    }
                }
            }
        }
    }

    fun toggleAudioPlayPause() {
        val current = _audioPlayerState.value
        if (current.activeDrop == null) return
        _audioPlayerState.value = current.copy(isPlaying = !current.isPlaying)
    }

    fun toggleBookmarkDrop(dropId: String) {
        viewModelScope.launch {
            repository.toggleBookmarkDrop(dropId)
        }
    }
}
