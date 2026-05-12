package com.catolog.app.data.repository

import com.catolog.app.data.model.LoginRequest
import com.catolog.app.data.model.RegisterRequest
import com.catolog.app.data.remote.ApiService
import com.catolog.app.util.Resource
import com.catolog.app.util.SessionManager
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val api: ApiService,
    private val session: SessionManager
) {
    suspend fun login(email: String, password: String): Resource<Unit> = try {
        val resp = api.login(LoginRequest(email, password))
        if (resp.isSuccessful && resp.body()?.success == true) {
            val data = resp.body()!!.data!!
            session.saveSession(data.token, data.user.id, data.user.username, data.user.role)
            Resource.Success(Unit)
        } else {
            Resource.Error(resp.body()?.message ?: "Giriş uğursuz oldu")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun register(email: String, username: String, password: String, role: String): Resource<Unit> = try {
        val resp = api.register(RegisterRequest(email, username, password, role))
        if (resp.isSuccessful && resp.body()?.success == true) {
            val data = resp.body()!!.data!!
            session.saveSession(data.token, data.user.id, data.user.username, data.user.role)
            Resource.Success(Unit)
        } else {
            Resource.Error(resp.body()?.message ?: "Qeydiyyat uğursuz oldu")
        }
    } catch (e: Exception) {
        Resource.Error(e.localizedMessage ?: "Şəbəkə xətası")
    }

    suspend fun logout() = session.clearSession()

    fun isLoggedIn() = session.isLoggedIn()
}
