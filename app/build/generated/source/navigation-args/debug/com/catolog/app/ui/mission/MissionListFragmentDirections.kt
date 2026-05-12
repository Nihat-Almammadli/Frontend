package com.catolog.app.ui.mission

import android.os.Bundle
import androidx.navigation.NavDirections
import com.catolog.app.R
import kotlin.Int
import kotlin.String

public class MissionListFragmentDirections private constructor() {
  private data class ActionMissionListToMissionDetail(
    public val missionId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_missionList_to_missionDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("missionId", this.missionId)
        return result
      }
  }

  public companion object {
    public fun actionMissionListToMissionDetail(missionId: String): NavDirections =
        ActionMissionListToMissionDetail(missionId)
  }
}
