package com.catolog.app.ui.mission

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class MissionDetailFragmentArgs(
  public val missionId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("missionId", this.missionId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("missionId", this.missionId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): MissionDetailFragmentArgs {
      bundle.setClassLoader(MissionDetailFragmentArgs::class.java.classLoader)
      val __missionId : String?
      if (bundle.containsKey("missionId")) {
        __missionId = bundle.getString("missionId")
        if (__missionId == null) {
          throw IllegalArgumentException("Argument \"missionId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"missionId\" is missing and does not have an android:defaultValue")
      }
      return MissionDetailFragmentArgs(__missionId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): MissionDetailFragmentArgs {
      val __missionId : String?
      if (savedStateHandle.contains("missionId")) {
        __missionId = savedStateHandle["missionId"]
        if (__missionId == null) {
          throw IllegalArgumentException("Argument \"missionId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"missionId\" is missing and does not have an android:defaultValue")
      }
      return MissionDetailFragmentArgs(__missionId)
    }
  }
}
