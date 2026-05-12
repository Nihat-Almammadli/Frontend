package com.catolog.app.data.repository

import com.catolog.app.data.model.LeaderboardEntry
import com.catolog.app.data.remote.ApiService
import com.catolog.app.util.Resource
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LeaderboardRepository @Inject constructor(private val api: ApiService) {

    suspend fun getMonthlyLeaderboard(): Resource<List<LeaderboardEntry>> = try {
        val resp = api.getMonthlyLeaderboard()
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "Reytinq yüklənmədi")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun getAllTimeLeaderboard(): Resource<List<LeaderboardEntry>> = try {
        val resp = api.getAllTimeLeaderboard()
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "Reytinq yüklənmədi")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }
}
