package com.catolog.data.repository

import com.catolog.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MissionRepository @Inject constructor() {

    private val _missions = MutableStateFlow(dummyMissions())

    fun getMissions(): Flow<List<Mission>> = _missions.asStateFlow()

    fun getMissionById(id: String): Flow<Mission?> =
        _missions.map { list -> list.firstOrNull { it.id == id } }

    fun getActiveMission(): Flow<Mission?> =
        _missions.map { list -> list.firstOrNull { it.status == MissionStatus.ACTIVE } }

    suspend fun startMission(id: String) {
        _missions.value = _missions.value.map { mission ->
            when {
                mission.id == id -> mission.copy(status = MissionStatus.ACTIVE)
                mission.status == MissionStatus.ACTIVE -> mission.copy(status = MissionStatus.AVAILABLE)
                else -> mission
            }
        }
    }

    suspend fun completeMissionStep(missionId: String, stepIndex: Int) {
        _missions.value = _missions.value.map { mission ->
            if (mission.id == missionId) {
                val updatedSteps = mission.steps.map { step ->
                    if (step.index == stepIndex) step.copy(isCompleted = true) else step
                }
                val allDone = updatedSteps.all { it.isCompleted }
                mission.copy(
                    steps = updatedSteps,
                    status = if (allDone) MissionStatus.COMPLETED else mission.status
                )
            } else mission
        }
    }

    private fun dummyMissions() = listOf(
        Mission(
            id = "m1",
            title = "Nizami Bağça Pişikləri",
            locationName = "Nizami Bağçası, Bakı",
            distanceKm = 0.4,
            points = 80,
            bonusPoints = 20,
            emoji = "🐱",
            category = MissionCategory.FEEDING,
            difficulty = MissionDifficulty.EASY,
            status = MissionStatus.ACTIVE,
            catCount = 6,
            description = "Nizami bağçasındakı 6 pişiyi qidalandırın və su qablarını doldurun.",
            steps = listOf(
                MissionStep(0, "Missiya yerinə gedin (Nizami Bağçası)", false),
                MissionStep(1, "Pişik koloniyasını tapın", false),
                MissionStep(2, "Qida qablarını doldurun", true),
                MissionStep(3, "Su qablarını yeniləyin", true),
                MissionStep(4, "Son foto çəkin", true)
            )
        ),
        Mission(
            id = "m2",
            title = "Xəzər Sahili Koloniyası",
            locationName = "Dənizkənarı Bulvar, km 2",
            distanceKm = 1.2,
            points = 120,
            bonusPoints = 40,
            emoji = "🐈‍⬛",
            category = MissionCategory.COLONY,
            difficulty = MissionDifficulty.MEDIUM,
            status = MissionStatus.AVAILABLE,
            catCount = 12,
            description = "Sahil boyunca 12 pişiklik böyük koloniyanı idarə edin.",
            steps = listOf(
                MissionStep(0, "GPS koordinatlarına gedin", false),
                MissionStep(1, "Bütün pişikləri sayın", true),
                MissionStep(2, "Qida paylaşdırın", true),
                MissionStep(3, "Xəstə pişikləri işarələyin", true),
                MissionStep(4, "Hesabatı göndərin", false)
            )
        ),
        Mission(
            id = "m3",
            title = "Dənizkənarı Park",
            locationName = "Qobustan Parkı",
            distanceKm = 2.8,
            points = 200,
            bonusPoints = 60,
            emoji = "😸",
            category = MissionCategory.HEALTH,
            difficulty = MissionDifficulty.HARD,
            status = MissionStatus.AVAILABLE,
            catCount = 3,
            description = "Xəstə pişikləri müəyyən edin və tibbi köməyə ehtiyac olanları bildirin.",
            steps = listOf(
                MissionStep(0, "Parka daxil olun (cənub girişi)", false),
                MissionStep(1, "3 xəstə pişiyi tapın", true),
                MissionStep(2, "Hər birinin fotounu çəkin", true),
                MissionStep(3, "Baxıcıya bildirin", false)
            )
        ),
        Mission(
            id = "m4",
            title = "Səbail Rayon Fövqəladə",
            locationName = "Səbail r-nu, küçə 7",
            distanceKm = 0.9,
            points = 250,
            bonusPoints = 100,
            emoji = "🚨",
            category = MissionCategory.EMERGENCY,
            difficulty = MissionDifficulty.HARD,
            status = MissionStatus.AVAILABLE,
            catCount = 1,
            description = "Yaralı pişik kömək gözləyir. Dərhal müdaxilə tələb olunur.",
            steps = listOf(
                MissionStep(0, "Yerə gedin", false),
                MissionStep(1, "Pişikin vəziyyətini qiymətləndirin", true),
                MissionStep(2, "Veterinara zəng edin", false),
                MissionStep(3, "Pişiyi təhlükəsiz yerdə saxlayın", true)
            )
        ),
        Mission(
            id = "m5",
            title = "Akademiya Şəhərciyi",
            locationName = "AMEA kompleksi",
            distanceKm = 3.5,
            points = 90,
            emoji = "🐾",
            category = MissionCategory.FEEDING,
            difficulty = MissionDifficulty.EASY,
            status = MissionStatus.LOCKED,
            catCount = 8,
            description = "Akademiya ərazisindəki 8 pişiyi qidalandırın.",
            steps = listOf(
                MissionStep(0, "Şəhərciyə gedin", false),
                MissionStep(1, "Qida paylaşdırın", true),
                MissionStep(2, "Hesabat göndərin", true)
            )
        )
    )
}
