package com.catolog.app.data.repository

import com.catolog.app.data.model.ClaimMissionResponse
import com.catolog.app.data.model.Mission
import com.catolog.app.data.model.PhotoSubmitResponse
import com.catolog.app.data.remote.ApiService
import com.catolog.app.util.Resource
import okhttp3.MultipartBody
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MissionRepository @Inject constructor(private val api: ApiService) {

    suspend fun getMissions(lat: Double? = null, lng: Double? = null): Resource<List<Mission>> = try {
        val resp = api.getMissions(lat, lng)
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!.content)
        } else {
            Resource.Error(resp.body()?.message ?: "Missiyalar yüklənmədi")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun getMissionDetail(id: Long): Resource<Mission> = try {
        val resp = api.getMissionDetail(id)
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "Missiya tapılmadı")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun claimMission(id: Long): Resource<ClaimMissionResponse> = try {
        val resp = api.claimMission(id)
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "Missiya götürülmədi")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun submitStepPhoto(
        missionId: Long,
        stepIndex: Int,
        photo: MultipartBody.Part
    ): Resource<PhotoSubmitResponse> = try {
        val resp = api.submitStepPhoto(missionId, stepIndex, photo)
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "Foto göndərilmədi")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }
}
