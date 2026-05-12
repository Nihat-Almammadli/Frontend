package com.catolog.app.ui.mission

import android.os.Bundle
import androidx.navigation.NavDirections
import com.catolog.app.R
import kotlin.Int
import kotlin.String

public class MissionDetailFragmentDirections private constructor() {
  private data class ActionMissionDetailToAiCamera(
    public val missionId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_missionDetail_to_aiCamera

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("missionId", this.missionId)
        return result
      }
  }

  public companion object {
    public fun actionMissionDetailToAiCamera(missionId: String): NavDirections =
        ActionMissionDetailToAiCamera(missionId)
  }
}
