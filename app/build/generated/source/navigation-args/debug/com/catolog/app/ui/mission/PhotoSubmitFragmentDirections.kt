package com.catolog.app.ui.mission

import android.os.Bundle
import androidx.navigation.NavDirections
import com.catolog.app.R
import kotlin.Int
import kotlin.Long
import kotlin.String

public class PhotoSubmitFragmentDirections private constructor() {
  private data class ActionPhotoSubmitSelf(
    public val missionId: Long,
    public val stepIndex: Int,
    public val stepTitle: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_photoSubmit_self

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("missionId", this.missionId)
        result.putInt("stepIndex", this.stepIndex)
        result.putString("stepTitle", this.stepTitle)
        return result
      }
  }

  public companion object {
    public fun actionPhotoSubmitSelf(
      missionId: Long,
      stepIndex: Int,
      stepTitle: String,
    ): NavDirections = ActionPhotoSubmitSelf(missionId, stepIndex, stepTitle)
  }
}
