package com.catolog.app.data.repository

import com.catolog.app.data.model.User
import com.catolog.app.data.remote.ApiService
import com.catolog.app.util.Resource
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepository @Inject constructor(private val api: ApiService) {

    suspend fun getMyProfile(): Resource<User> = try {
        val resp = api.getMyProfile()
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "Profil yüklənmədi")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun getUserProfile(userId: Long): Resource<User> = try {
        val resp = api.getUserProfile(userId)
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "İstifadəçi tapılmadı")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun updateProfile(displayName: String, photo: MultipartBody.Part?): Resource<User> = try {
        val nameBody = displayName.toRequestBody()
        val resp = api.updateProfile(nameBody, photo)
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "Profil yenilənmədi")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun followUser(userId: Long): Resource<Unit> = try {
        val resp = api.followUser(userId)
        if (resp.isSuccessful) Resource.Success(Unit)
        else Resource.Error("İzləmə uğursuz oldu")
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun unfollowUser(userId: Long): Resource<Unit> = try {
        val resp = api.unfollowUser(userId)
        if (resp.isSuccessful) Resource.Success(Unit)
        else Resource.Error("Əməliyyat uğursuz oldu")
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }
}
