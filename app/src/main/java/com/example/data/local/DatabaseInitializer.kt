package com.example.data.local

object DatabaseInitializer {

    suspend fun seedDatabase(database: AppDatabase) {
        val communityDao = database.communityDao()
        val protocolDao = database.protocolDao()
        val userDao = database.userDao()
        val creatorDropDao = database.creatorDropDao()

        // 1. Seed Communities
        val communities = listOf(
            CommunityEntity(
                id = "comm_mindset",
                title = "Mindset & Neuroplasticity",
                description = "Rewire limiting belief loops, master stoic cognitive frameworks, and build cognitive resilience through applied neurobiology.",
                iconName = "psychology",
                category = "Mental Mastery",
                membersCount = 1420,
                bannerGradientStart = 0xFF4338CA,
                bannerGradientEnd = 0xFF6366F1,
                isJoined = true,
                tags = "Neuroscience, Stoicism, Growth, Habits"
            ),
            CommunityEntity(
                id = "comm_deepwork",
                title = "Deep Work & Flow State",
                description = "High-yield cognitive sprints, distraction eradication, Pomodoro & Ultradian rhythm execution rooms.",
                iconName = "bolt",
                category = "Productivity",
                membersCount = 2180,
                bannerGradientStart = 0xFF0E7490,
                bannerGradientEnd = 0xFF06B6D4,
                isJoined = true,
                tags = "Flow State, Deep Work, Cal Newport, Focus"
            ),
            CommunityEntity(
                id = "comm_biohacking",
                title = "Circadian Biology & Energy",
                description = "Evidence-based protocols: morning solar photon capture, cold thermogenesis, NSDR recovery, and mitochondrial optimization.",
                iconName = "favorite",
                category = "Health & Biology",
                membersCount = 1840,
                bannerGradientStart = 0xFF047857,
                bannerGradientEnd = 0xFF10B981,
                isJoined = true,
                tags = "Huberman, Sleep, NSDR, Cold Plunge"
            ),
            CommunityEntity(
                id = "comm_creator",
                title = "Creator Inner Circle & AMA",
                description = "Exclusive masterclasses, behind-the-scenes content drafts, live voice AMAs, and weekly project accountability directly with the creator.",
                iconName = "stars",
                category = "Creator Mastermind",
                membersCount = 3450,
                bannerGradientStart = 0xFF7C3AED,
                bannerGradientEnd = 0xFFA855F7,
                isJoined = true,
                tags = "VIP, Audio Drops, Masterclass, Q&A"
            ),
            CommunityEntity(
                id = "comm_stoic",
                title = "Emotional Mastery & Stoicism",
                description = "Dichotomy of control, voluntary discomfort, obstacle transformation, and evening Marcus Aurelius cognitive audits.",
                iconName = "balance",
                category = "Philosophy & Resilience",
                membersCount = 980,
                bannerGradientStart = 0xFFB45309,
                bannerGradientEnd = 0xFFF59E0B,
                isJoined = false,
                tags = "Seneca, Marcus Aurelius, Emotional Composure"
            )
        )
        communityDao.insertCommunities(communities)

        // 2. Seed Channels for Communities
        val channels = listOf(
            // Channels for comm_mindset
            ChannelEntity("chan_mind_ann", "comm_mindset", "announcements", "Official updates, weekly themes, and research papers", "ANNOUNCEMENT", 0),
            ChannelEntity("chan_mind_wins", "comm_mindset", "daily-wins-proof", "Share breakthrough moments and proof of daily habit consistency", "PROTOCOL_LOGS", 2),
            ChannelEntity("chan_mind_proto", "comm_mindset", "science-protocols", "Discuss neuroplasticity exercises and cognitive restructuring", "TEXT", 1),
            ChannelEntity("chan_mind_gen", "comm_mindset", "general-discussion", "Open forum for mindset shifts, books, and insights", "TEXT", 0),
            ChannelEntity("chan_mind_voice", "comm_mindset", "mindset-study-room", "Silent accountability room & group reflection", "VOICE_STAGE", 4),

            // Channels for comm_deepwork
            ChannelEntity("chan_deep_ann", "comm_deepwork", "announcements", "Sprint schedules and focus challenges", "ANNOUNCEMENT", 0),
            ChannelEntity("chan_deep_sprint", "comm_deepwork", "flow-sprint-logs", "Post your 90-min target output and celebrate completion", "PROTOCOL_LOGS", 5),
            ChannelEntity("chan_deep_gen", "comm_deepwork", "general-focus", "Tools, apps, digital minimalism, and focus rituals", "TEXT", 0),
            ChannelEntity("chan_deep_voice", "comm_deepwork", "live-deep-work-stage", "Live 90/20 Ultradian Pomodoro Session (Active)", "VOICE_STAGE", 12),

            // Channels for comm_biohacking
            ChannelEntity("chan_bio_ann", "comm_biohacking", "announcements", "Biology protocol releases & sleep research", "ANNOUNCEMENT", 0),
            ChannelEntity("chan_bio_sun", "comm_biohacking", "morning-sunlight-checkin", "Photos & confirmation of early photon exposure", "PROTOCOL_LOGS", 3),
            ChannelEntity("chan_bio_nsdr", "comm_biohacking", "nsdr-recovery-chat", "Non-Sleep Deep Rest experiences and sleep architecture logs", "TEXT", 0),
            ChannelEntity("chan_bio_gen", "comm_biohacking", "biohacking-qna", "Supplements, cold plunge, sauna, nutrition science", "TEXT", 0),

            // Channels for comm_creator
            ChannelEntity("chan_creat_broadcast", "comm_creator", "creator-audio-drops", "Daily 3-5 min actionable voice notes & mini-lectures", "ANNOUNCEMENT", 1),
            ChannelEntity("chan_creat_ama", "comm_creator", "ask-me-anything", "Submit questions for creator's upcoming video breakdown", "TEXT", 0),
            ChannelEntity("chan_creat_projects", "comm_creator", "weekly-action-projects", "Creator assignments with community feedback", "PROTOCOL_LOGS", 0),
            ChannelEntity("chan_creat_lounge", "comm_creator", "inner-circle-lounge", "High-vibe casual chats with fellow committed achievers", "TEXT", 0)
        )
        communityDao.insertChannels(channels)

        // 3. Seed Posts
        val posts = listOf(
            PostEntity(
                channelId = "chan_mind_ann",
                communityId = "comm_mindset",
                authorName = "Arvind (Creator & Guide)",
                authorRole = "CREATOR",
                authorAvatar = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150",
                content = "🌟 Welcome everyone to Ascend! We created this space to move away from passive self-help video bingeing and step directly into active, neuro-verified execution.\n\nEvery protocol here is mapped to real neuroscience literature (synaptic pruning, dopamine baseline restoration, circadian entrainment). Start with the '21-Day Dopamine Reset' in the Protocols tab!",
                timestamp = "2 hours ago",
                tag = "Announcement",
                likesCount = 142,
                commentsCount = 28,
                isLiked = true,
                isPinned = true
            ),
            PostEntity(
                channelId = "chan_mind_wins",
                communityId = "comm_mindset",
                authorName = "Dev Malhotra",
                authorRole = "ALPHA_MEMBER",
                authorAvatar = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150",
                content = "🔥 Day 14 of 21-Day Dopamine Reset completed!\n\nI was skeptical about the 'Morning Friction Hour' (no phone for 60 mins after waking), but my morning cortisol spike has normalized. Brain fog has cleared up dramatically. Logged 2 Deep Work sprints today without feeling the urge to doomscroll.",
                timestamp = "3 hours ago",
                tag = "ProtocolProof",
                likesCount = 48,
                commentsCount = 6,
                isLiked = false,
                isPinned = false,
                protocolBadge = "21-Day Dopamine Reset (Day 14/21)"
            ),
            PostEntity(
                channelId = "chan_mind_wins",
                communityId = "comm_mindset",
                authorName = "Ananya Sharma",
                authorRole = "MEMBER",
                authorAvatar = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=150",
                content = "✨ Big win: Replaced my evening Netflix binge with 10 mins of NSDR + reading. Woke up with a WHOOP recovery score of 94%—my highest this month! Thank you team for the accountability.",
                timestamp = "5 hours ago",
                tag = "DailyWin",
                likesCount = 35,
                commentsCount = 4,
                isLiked = true,
                protocolBadge = "NSDR Sleep Protocol"
            ),
            PostEntity(
                channelId = "chan_mind_gen",
                communityId = "comm_mindset",
                authorName = "Karan Verma",
                authorRole = "MEMBER",
                authorAvatar = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=150",
                content = "Question for the community: When doing cognitive restructuring on imposter syndrome, how do you handle intense physiological anxiety triggers before giving a high-stakes presentation?",
                timestamp = "6 hours ago",
                tag = "Question",
                likesCount = 19,
                commentsCount = 8,
                isLiked = false
            ),
            PostEntity(
                channelId = "chan_deep_sprint",
                communityId = "comm_deepwork",
                authorName = "Rohit Patel",
                authorRole = "MENTOR",
                authorAvatar = "https://images.unsplash.com/photo-1522075469751-3a6694fb2f61?w=150",
                content = "⚡ Completed 90-min Ultradian Deep Work Block: Finished drafting the complete system architecture for our new project. Used 40Hz binaural beats and phone in another room. Zero task switching.",
                timestamp = "1 hour ago",
                tag = "ProtocolProof",
                likesCount = 56,
                commentsCount = 3,
                isLiked = true,
                protocolBadge = "Ultradian 90-Min Sprint"
            ),
            PostEntity(
                channelId = "chan_creat_broadcast",
                communityId = "comm_creator",
                authorName = "Arvind (Creator & Guide)",
                authorRole = "CREATOR",
                authorAvatar = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150",
                content = "🎙️ NEW AUDIO DROP: 'The Myth of Frictionless Motivation'.\n\nWhy waiting to feel motivated before starting hard work is a biological trap. Listen in the Creator Lounge tab and apply the 5-Minute Micro-Friction Rule today!",
                timestamp = "4 hours ago",
                tag = "Masterclass",
                likesCount = 210,
                commentsCount = 45,
                isLiked = true,
                isPinned = true
            )
        )
        communityDao.insertPosts(posts)

        // 4. Seed Comments
        val comments = listOf(
            CommentEntity(
                postId = 2,
                authorName = "Arvind (Creator & Guide)",
                authorAvatar = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150",
                authorRole = "CREATOR",
                content = "Incredible discipline Dev! Day 14 is where the synaptic density in your prefrontal cortex starts showing palpable executive control gains. Keep going!",
                timestamp = "2 hours ago"
            ),
            CommentEntity(
                postId = 2,
                authorName = "Priya Rao",
                authorAvatar = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150",
                authorRole = "MEMBER",
                content = "This inspired me to start my Day 1 today! Phone is going into the lockbox tonight.",
                timestamp = "1 hour ago"
            ),
            CommentEntity(
                postId = 4,
                authorName = "Arvind (Creator & Guide)",
                authorAvatar = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150",
                authorRole = "CREATOR",
                content = "Great question Karan! Use the 'Physiological Sigh' (two quick inhales through the nose, long slow exhale through the mouth, repeated 3 times). It rapidly offloads CO2 and immediately activates the parasympathetic brake via the vagus nerve.",
                timestamp = "5 hours ago"
            )
        )
        comments.forEach { communityDao.insertComment(it) }

        // 5. Seed Science Protocols
        val protocols = listOf(
            ProtocolEntity(
                id = "proto_dopamine",
                title = "21-Day Dopamine Reset & Neural Baseline",
                subtitle = "Neuro-chemical detoxification to eliminate brain fog, rebuild attention span, and restore intrinsic motivation.",
                durationDays = 21,
                category = "Dopamine & Focus",
                difficulty = "Advanced",
                scientificBasis = "Chronic stimulation from short-form content down-regulates D2 dopamine receptors in the ventral striatum. A 21-day structured protocol with progressive friction rebuilds receptor sensitivity and restores deep satisfaction from high-effort cognitive tasks.",
                neuroscienceSnippet = "Upregulates D2 dopamine receptor binding density in the striatum & prefrontal cortex.",
                iconName = "psychology",
                bannerStart = 0xFF1E1B4B,
                bannerEnd = 0xFF4338CA,
                totalParticipants = 3240,
                isEnrolled = true,
                currentDay = 5,
                completedDaysCount = 4
            ),
            ProtocolEntity(
                id = "proto_sunlight",
                title = "Circadian Solar & Cold Influx Protocol",
                subtitle = "Huberman-inspired circadian alignment for peak daytime energy and rapid sleep onset latency.",
                durationDays = 14,
                category = "Sleep & Circadian",
                difficulty = "Beginner",
                scientificBasis = "Morning photon capture by melanopsin retinal ganglion cells signals the suprachiasmatic nucleus (SCN) to trigger cortisol peaking and start the biochemical countdown for nighttime melatonin synthesis.",
                neuroscienceSnippet = "Times cortisol peak +1.5h post-waking and optimizes adenosine sleep pressure clearance.",
                iconName = "wb_sunny",
                bannerStart = 0xFF064E3B,
                bannerEnd = 0xFF059669,
                totalParticipants = 4120,
                isEnrolled = true,
                currentDay = 7,
                completedDaysCount = 6
            ),
            ProtocolEntity(
                id = "proto_deepwork",
                title = "Ultradian 90-Min Deep Work Sprint",
                subtitle = "Elite cognitive output method aligning with human 90-minute biological basic rest-activity cycles.",
                durationDays = 30,
                category = "Focus Mastery",
                difficulty = "Intermediate",
                scientificBasis = "Human sustained attention is regulated by 90-minute Ultradian Rhythms (Kleitman BRAC model). Focusing beyond 90 minutes induces cognitive fatigue and error rates; intentional sprints followed by visual decompression maintain maximum throughput.",
                neuroscienceSnippet = "Maximizes acetylcholine concentration in the parietal and frontal cortices.",
                iconName = "timer",
                bannerStart = 0xFF0C4A6E,
                bannerEnd = 0xFF0284C7,
                totalParticipants = 2890,
                isEnrolled = false,
                currentDay = 1,
                completedDaysCount = 0
            ),
            ProtocolEntity(
                id = "proto_nsdr",
                title = "Evening NSDR & Parasympathetic Down-regulation",
                subtitle = "Non-Sleep Deep Rest system for deep neuro-regeneration, memory consolidation, and stress reduction.",
                durationDays = 14,
                category = "Recovery & Sleep",
                difficulty = "Beginner",
                scientificBasis = "NSDR shifts brainwave activity from high-frequency beta waves into theta and delta states without requiring sleep, accelerating skill consolidation by up to 3x and reducing systemic cortisol.",
                neuroscienceSnippet = "Restores striatal dopamine reserves and enhances autonomic nervous system balance.",
                iconName = "bedtime",
                bannerStart = 0xFF3B0764,
                bannerEnd = 0xFF7E22CE,
                totalParticipants = 1950,
                isEnrolled = false,
                currentDay = 1,
                completedDaysCount = 0
            ),
            ProtocolEntity(
                id = "proto_stoic",
                title = "Stoic Cognitive Audit & Dichotomy of Control",
                subtitle = "Daily mental hygiene ritual based on ancient Roman Stoicism and modern Cognitive Behavioral Therapy (CBT).",
                durationDays = 21,
                category = "Mindset & Stoicism",
                difficulty = "Intermediate",
                scientificBasis = "Categorizing daily stressors into controllable vs. non-controllable factors activates the dorsolateral prefrontal cortex (dlPFC) and downregulates amygdala hyperactivity, curbing reactive anxiety.",
                neuroscienceSnippet = "Strengthens top-down cognitive inhibition over emotional stress reflexes.",
                iconName = "balance",
                bannerStart = 0xFF78350F,
                bannerEnd = 0xFFD97706,
                totalParticipants = 1680,
                isEnrolled = false,
                currentDay = 1,
                completedDaysCount = 0
            )
        )
        protocolDao.insertProtocols(protocols)

        // 6. Seed Protocol Steps for proto_dopamine (Day 1-5)
        val protocolSteps = listOf(
            // Dopamine Day 5 (Current active day)
            ProtocolStepEntity(
                protocolId = "proto_dopamine",
                dayNumber = 5,
                stepTitle = "Morning Digital Blackout (60 Mins)",
                stepDescription = "Zero phone, laptop, or screen interactions for the first 60 minutes after waking. Let your endogenous dopamine baseline establish naturally without hyper-stimulation.",
                stepDurationMinutes = 60,
                hasTimer = true,
                isCompleted = true
            ),
            ProtocolStepEntity(
                protocolId = "proto_dopamine",
                dayNumber = 5,
                stepTitle = "Dopamine Friction Audit",
                stepDescription = "Identify 2 micro-triggers where you impulsively reach for high-stimulation feeds (e.g. elevator rides, meals). Replace with conscious deep breathing.",
                stepDurationMinutes = 10,
                hasTimer = false,
                isCompleted = false
            ),
            ProtocolStepEntity(
                protocolId = "proto_dopamine",
                dayNumber = 5,
                stepTitle = "45-Minute Monotask Deep Sprint",
                stepDescription = "Work on your single most difficult intellectual problem with zero browser tabs or music lyrics. Monotasking rebuilds attentional muscle.",
                stepDurationMinutes = 45,
                hasTimer = true,
                isCompleted = false
            ),
            ProtocolStepEntity(
                protocolId = "proto_dopamine",
                dayNumber = 5,
                stepTitle = "Evening Gratitude & Dopamine Synthesis Journal",
                stepDescription = "Write down 3 things you earned through effort today. Savoring effort rewires dopamine to reward striving rather than passive consumption.",
                stepDurationMinutes = 10,
                hasTimer = false,
                isCompleted = false
            ),

            // Sunlight Day 7 (Current active day)
            ProtocolStepEntity(
                protocolId = "proto_sunlight",
                dayNumber = 7,
                stepTitle = "15-Minute Direct Morning Solar Exposure",
                stepDescription = "Get outside within 30-60 minutes of sunrise. Do not wear sunglasses. If cloudy, extend to 20 minutes.",
                stepDurationMinutes = 15,
                hasTimer = true,
                isCompleted = true
            ),
            ProtocolStepEntity(
                protocolId = "proto_sunlight",
                dayNumber = 7,
                stepTitle = "Electrolyte & Hydration Priming Stack",
                stepDescription = "Drink 500ml of room-temperature water with a pinch of Himalayan pink salt and lemon to restore cellular hydration.",
                stepDurationMinutes = 5,
                hasTimer = false,
                isCompleted = true
            ),
            ProtocolStepEntity(
                protocolId = "proto_sunlight",
                dayNumber = 7,
                stepTitle = "60-Second Cold Shower Burst",
                stepDescription = "End your morning shower with 60 seconds of cold water. Triggers sustained 250% dopamine elevation for up to 3 hours.",
                stepDurationMinutes = 1,
                hasTimer = true,
                isCompleted = false
            )
        )
        protocolDao.insertProtocolSteps(protocolSteps)

        // 7. Seed Creator Drops (Audio Masterclasses & Thoughts)
        val creatorDrops = listOf(
            CreatorDropEntity(
                id = "drop_1",
                title = "The Myth of Frictionless Motivation",
                description = "Why waiting to feel motivated before acting is biologically backwards, and how action generates dopamine momentum.",
                durationText = "4:45 min",
                category = "Neuroscience & Mindset",
                notes = "Key Insights:\n1. Motivation is an emotional byproduct of action, not the prerequisite.\n2. The anterior mid-cingulate cortex (aMCC) grows only when doing things you do NOT want to do.\n3. The 5-Minute Micro-Friction Rule: Commit to just 300 seconds of effort.",
                date = "Today",
                listensCount = 1420,
                isBookmarked = true,
                audioDurationSec = 285
            ),
            CreatorDropEntity(
                id = "drop_2",
                title = "Designing an Unbreakable Morning Routine",
                description = "The exact 3-step biological sequence for high energy, mental clarity, and zero morning dread.",
                durationText = "6:10 min",
                category = "Circadian Biology",
                notes = "Key Insights:\n1. Light -> Cortisol -> Energy.\n2. Hydration stack precedes caffeine intake (delay coffee 90 mins to clear adenosine).\n3. Cold immersion activates norepinephrine without jitteriness.",
                date = "Yesterday",
                listensCount = 2890,
                isBookmarked = true,
                audioDurationSec = 370
            ),
            CreatorDropEntity(
                id = "drop_3",
                title = "How to Destroy Imposter Syndrome via Stoic CBT",
                description = "Transform self-doubt into razor-sharp focus using the Marcus Aurelius objective framing technique.",
                durationText = "5:30 min",
                category = "Stoicism",
                notes = "Key Insights:\n1. Strip events of subjective value judgments.\n2. Ask: 'What is inside my direct circle of influence right now?'\n3. View friction as an opportunity for character calibration.",
                date = "3 days ago",
                listensCount = 3120,
                isBookmarked = false,
                audioDurationSec = 330
            ),
            CreatorDropEntity(
                id = "drop_4",
                title = "The Deep Work Blueprint for High Output",
                description = "Eliminate shallow work and structure your day around 2 pristine 90-minute cognitive sprint blocks.",
                durationText = "7:15 min",
                category = "Productivity",
                notes = "Key Insights:\n1. Attention residue from quick email checks degrades IQ by 10-15 points.\n2. Batch communications into 2 fixed 30-min windows.\n3. Protect the morning golden 3 hours ruthlessly.",
                date = "5 days ago",
                listensCount = 4510,
                isBookmarked = false,
                audioDurationSec = 435
            )
        )
        creatorDropDao.insertCreatorDrops(creatorDrops)

        // 8. Seed User Profile
        val profile = UserProfileEntity(
            id = "user_main",
            name = "Alex Vance",
            handle = "@alex_vance",
            avatarUrl = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=150",
            streakDays = 14,
            totalXp = 2850,
            level = 7,
            currentTitle = "Protocol Disciple",
            bio = "Rewiring my brain for deep work & physical vitality. Currently on Day 5 of the 21-Day Dopamine Reset.",
            joinedCommunitiesCount = 4,
            completedProtocolsCount = 2
        )
        userDao.insertUserProfile(profile)

        // 9. Seed Daily CheckIns for past days to form habit heatmap
        val checkIns = listOf(
            DailyCheckInEntity(dateIso = "2026-08-20", mood = "High", energyScore = 8, deepWorkMinutes = 120, completedHabitsCount = 4, reflectionNotes = "Solid focus on project architecture", dopamineScore = 85),
            DailyCheckInEntity(dateIso = "2026-08-21", mood = "Peak", energyScore = 9, deepWorkMinutes = 180, completedHabitsCount = 5, reflectionNotes = "Completed 2 full ultradian cycles", dopamineScore = 90),
            DailyCheckInEntity(dateIso = "2026-08-22", mood = "Balanced", energyScore = 7, deepWorkMinutes = 90, completedHabitsCount = 3, reflectionNotes = "Took outdoor walk, restored energy", dopamineScore = 75),
            DailyCheckInEntity(dateIso = "2026-08-23", mood = "Peak", energyScore = 9, deepWorkMinutes = 150, completedHabitsCount = 5, reflectionNotes = "Cold shower + morning sunlight stack hit perfectly", dopamineScore = 95),
            DailyCheckInEntity(dateIso = "2026-08-24", mood = "High", energyScore = 8, deepWorkMinutes = 120, completedHabitsCount = 4, reflectionNotes = "Resisted social media urges during work block", dopamineScore = 88),
            DailyCheckInEntity(dateIso = "2026-08-25", mood = "High", energyScore = 8, deepWorkMinutes = 135, completedHabitsCount = 4, reflectionNotes = "NSDR session eliminated afternoon fatigue", dopamineScore = 86),
            DailyCheckInEntity(dateIso = "2026-08-26", mood = "Peak", energyScore = 9, deepWorkMinutes = 90, completedHabitsCount = 3, reflectionNotes = "Day 5 Dopamine protocol active", dopamineScore = 92)
        )
        checkIns.forEach { userDao.insertCheckIn(it) }
    }
}
