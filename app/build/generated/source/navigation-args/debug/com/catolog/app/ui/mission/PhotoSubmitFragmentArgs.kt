package com.catolog.app.ui.mission

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.jvm.JvmStatic

public data class PhotoSubmitFragmentArgs(
  public val missionId: Long,
  public val stepIndex: Int,
  public val stepTitle: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("missionId", this.missionId)
    result.putInt("stepIndex", this.stepIndex)
    result.putString("stepTitle", this.stepTitle)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("missionId", this.missionId)
    result.set("stepIndex", this.stepIndex)
    result.set("stepTitle", this.stepTitle)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): PhotoSubmitFragmentArgs {
      bundle.setClassLoader(PhotoSubmitFragmentArgs::class.java.classLoader)
      val __missionId : Long
      if (bundle.containsKey("missionId")) {
        __missionId = bundle.getLong("missionId")
      } else {
        throw IllegalArgumentException("Required argument \"missionId\" is missing and does not have an android:defaultValue")
      }
      val __stepIndex : Int
      if (bundle.containsKey("stepIndex")) {
        __stepIndex = bundle.getInt("stepIndex")
      } else {
        throw IllegalArgumentException("Required argument \"stepIndex\" is missing and does not have an android:defaultValue")
      }
      val __stepTitle : String?
      if (bundle.containsKey("stepTitle")) {
        __stepTitle = bundle.getString("stepTitle")
        if (__stepTitle == null) {
          throw IllegalArgumentException("Argument \"stepTitle\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"stepTitle\" is missing and does not have an android:defaultValue")
      }
      return PhotoSubmitFragmentArgs(__missionId, __stepIndex, __stepTitle)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): PhotoSubmitFragmentArgs {
      val __missionId : Long?
      if (savedStateHandle.contains("missionId")) {
        __missionId = savedStateHandle["missionId"]
        if (__missionId == null) {
          throw IllegalArgumentException("Argument \"missionId\" of type long does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"missionId\" is missing and does not have an android:defaultValue")
      }
      val __stepIndex : Int?
      if (savedStateHandle.contains("stepIndex")) {
        __stepIndex = savedStateHandle["stepIndex"]
        if (__stepIndex == null) {
          throw IllegalArgumentException("Argument \"stepIndex\" of type integer does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"stepIndex\" is missing and does not have an android:defaultValue")
      }
      val __stepTitle : String?
      if (savedStateHandle.contains("stepTitle")) {
        __stepTitle = savedStateHandle["stepTitle"]
        if (__stepTitle == null) {
          throw IllegalArgumentException("Argument \"stepTitle\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"stepTitle\" is missing and does not have an android:defaultValue")
      }
      return PhotoSubmitFragmentArgs(__missionId, __stepIndex, __stepTitle)
    }
  }
}
