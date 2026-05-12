package com.catolog.app.data.repository

import com.catolog.app.data.model.Comment
import com.catolog.app.data.model.FeedPost
import com.catolog.app.data.remote.ApiService
import com.catolog.app.util.Resource
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FeedRepository @Inject constructor(private val api: ApiService) {

    suspend fun getFeed(page: Int = 0): Resource<List<FeedPost>> = try {
        val resp = api.getFeed(page)
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!.content)
        } else {
            Resource.Error(resp.body()?.message ?: "Lent yüklənmədi")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun getPostDetail(id: Long): Resource<FeedPost> = try {
        val resp = api.getPostDetail(id)
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "Post tapılmadı")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun getComments(postId: Long): Resource<List<Comment>> = try {
        val resp = api.getComments(postId)
        if (resp.isSuccessful && resp.body()?.success == true) {
            Resource.Success(resp.body()!!.data!!)
        } else {
            Resource.Error(resp.body()?.message ?: "Şərhlər yüklənmədi")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun toggleLike(postId: Long, isLiked: Boolean): Resource<Unit> = try {
        val resp = if (isLiked) api.unlikePost(postId) else api.likePost(postId)
        if (resp.isSuccessful) Resource.Success(Unit)
        else Resource.Error("Əməliyyat uğursuz oldu")
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }
}
