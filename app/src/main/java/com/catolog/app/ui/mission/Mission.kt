package com.catolog.data.model

data class Mission(
    val id: String,
    val title: String,
    val locationName: String,
    val distanceKm: Double,
    val points: Int,
    val bonusPoints: Int = 0,
    val emoji: String,
    val category: MissionCategory,
    val difficulty: MissionDifficulty,
    val status: MissionStatus,
    val steps: List<MissionStep>,
    val durationMinutes: Int = 30,
    val catCount: Int = 0,
    val description: String = ""
)

data class MissionStep(
    val index: Int,
    val instruction: String,
    val photoRequired: Boolean = false,
    val isCompleted: Boolean = false
)

enum class MissionCategory { FEEDING, HEALTH, COLONY, EMERGENCY }
enum class MissionDifficulty { EASY, MEDIUM, HARD }
enum class MissionStatus { AVAILABLE, ACTIVE, COMPLETED, LOCKED }
