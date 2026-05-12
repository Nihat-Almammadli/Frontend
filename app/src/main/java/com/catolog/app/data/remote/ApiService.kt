package com.catolog.app.data.remote

import com.catolog.app.data.model.*
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ── Auth ──────────────────────────────────────────────

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<AuthResponse>>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<AuthResponse>>

    // ── User / Profile ────────────────────────────────────

    @GET("users/me")
    suspend fun getMyProfile(): Response<ApiResponse<User>>

    @GET("users/{id}")
    suspend fun getUserProfile(@Path("id") userId: Long): Response<ApiResponse<User>>

    @Multipart
    @PUT("users/me")
    suspend fun updateProfile(
        @Part("display_name") displayName: okhttp3.RequestBody,
        @Part photo: MultipartBody.Part?
    ): Response<ApiResponse<User>>

    @POST("users/{id}/follow")
    suspend fun followUser(@Path("id") userId: Long): Response<ApiResponse<Unit>>

    @DELETE("users/{id}/follow")
    suspend fun unfollowUser(@Path("id") userId: Long): Response<ApiResponse<Unit>>

    // ── Missions ──────────────────────────────────────────

    @GET("missions")
    suspend fun getMissions(
        @Query("lat") lat: Double? = null,
        @Query("lng") lng: Double? = null,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): Response<ApiResponse<PagedResponse<Mission>>>

    @GET("missions/{id}")
    suspend fun getMissionDetail(@Path("id") id: Long): Response<ApiResponse<Mission>>

    @POST("missions/{id}/claim")
    suspend fun claimMission(@Path("id") id: Long): Response<ApiResponse<ClaimMissionResponse>>

    @Multipart
    @POST("missions/{id}/steps/{stepIndex}/submit")
    suspend fun submitStepPhoto(
        @Path("id") missionId: Long,
        @Path("stepIndex") stepIndex: Int,
        @Part photo: MultipartBody.Part
    ): Response<ApiResponse<PhotoSubmitResponse>>

    // ── Feed ──────────────────────────────────────────────

    @GET("feed")
    suspend fun getFeed(
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): Response<ApiResponse<PagedResponse<FeedPost>>>

    @GET("feed/{id}")
    suspend fun getPostDetail(@Path("id") id: Long): Response<ApiResponse<FeedPost>>

    @GET("feed/{id}/comments")
    suspend fun getComments(@Path("id") postId: Long): Response<ApiResponse<List<Comment>>>

    @POST("feed/{id}/like")
    suspend fun likePost(@Path("id") postId: Long): Response<ApiResponse<Unit>>

    @DELETE("feed/{id}/like")
    suspend fun unlikePost(@Path("id") postId: Long): Response<ApiResponse<Unit>>

    // ── Leaderboard ───────────────────────────────────────

    @GET("leaderboard/monthly")
    suspend fun getMonthlyLeaderboard(): Response<ApiResponse<List<LeaderboardEntry>>>

    @GET("leaderboard/alltime")
    suspend fun getAllTimeLeaderboard(): Response<ApiResponse<List<LeaderboardEntry>>>
}
