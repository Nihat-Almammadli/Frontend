package com.catolog.app.data.model

import com.google.gson.annotations.SerializedName

// ── Auth ────────────────────────────────────────────────

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val email: String,
    val username: String,
    val password: String,
    val role: String  // "FEEDER" | "FOLLOWER" | "BOTH"
)

data class AuthResponse(
    val token: String,
    val user: User
)

// ── User ────────────────────────────────────────────────

data class User(
    val id: Long,
    val email: String,
    val username: String,
    @SerializedName("display_name") val displayName: String,
    @SerializedName("profile_photo_url") val profilePhotoUrl: String?,
    val role: String,
    @SerializedName("monthly_points") val monthlyPoints: Int,
    @SerializedName("lifetime_points") val lifetimePoints: Int,
    @SerializedName("follower_count") val followerCount: Int,
    @SerializedName("following_count") val followingCount: Int,
    @SerializedName("mission_count") val missionCount: Int,
    @SerializedName("is_following") val isFollowing: Boolean = false
)

// ── Mission ─────────────────────────────────────────────

data class Mission(
    val id: Long,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val address: String,
    val points: Int,
    val status: String,  // "AVAILABLE" | "IN_PROGRESS" | "COMPLETED" | "ARCHIVED"
    @SerializedName("distance_meters") val distanceMeters: Double?,
    val steps: List<MissionStep>,
    @SerializedName("created_at") val createdAt: String,
    @SerializedName("claimed_by") val claimedBy: String?
)

data class MissionStep(
    val id: Long,
    val index: Int,
    val title: String,
    val description: String,
    @SerializedName("is_completed") val isCompleted: Boolean = false
)

data class ClaimMissionResponse(
    @SerializedName("mission_id") val missionId: Long,
    @SerializedName("expires_at") val expiresAt: String,
    val message: String
)

data class PhotoSubmitResponse(
    @SerializedName("step_index") val stepIndex: Int,
    val passed: Boolean,
    val reason: String?,
    @SerializedName("attempts_left") val attemptsLeft: Int,
    @SerializedName("mission_completed") val missionCompleted: Boolean,
    @SerializedName("points_earned") val pointsEarned: Int?
)

// ── Feed ────────────────────────────────────────────────

data class FeedPost(
    val id: Long,
    val user: User,
    @SerializedName("mission_title") val missionTitle: String,
    @SerializedName("photo_url") val photoUrl: String,
    @SerializedName("points_earned") val pointsEarned: Int,
    @SerializedName("like_count") val likeCount: Int,
    @SerializedName("comment_count") val commentCount: Int,
    @SerializedName("is_liked") val isLiked: Boolean,
    @SerializedName("created_at") val createdAt: String,
    val caption: String?
)

data class Comment(
    val id: Long,
    val user: User,
    val text: String,
    @SerializedName("created_at") val createdAt: String
)

// ── Leaderboard ─────────────────────────────────────────

data class LeaderboardEntry(
    val rank: Int,
    val user: User,
    @SerializedName("monthly_points") val monthlyPoints: Int,
    @SerializedName("lifetime_points") val lifetimePoints: Int,
    @SerializedName("missions_completed") val missionsCompleted: Int
)

// ── Generic ─────────────────────────────────────────────

data class ApiResponse<T>(
    val success: Boolean,
    val data: T?,
    val message: String?
)

data class PagedResponse<T>(
    val content: List<T>,
    val page: Int,
    @SerializedName("total_pages") val totalPages: Int,
    @SerializedName("total_elements") val totalElements: Long
)
