package com.catolog.app.ui.feed

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class PostDetailFragmentArgs(
  public val postId: Long,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("postId", this.postId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("postId", this.postId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): PostDetailFragmentArgs {
      bundle.setClassLoader(PostDetailFragmentArgs::class.java.classLoader)
      val __postId : Long
      if (bundle.containsKey("postId")) {
        __postId = bundle.getLong("postId")
      } else {
        throw IllegalArgumentException("Required argument \"postId\" is missing and does not have an android:defaultValue")
      }
      return PostDetailFragmentArgs(__postId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): PostDetailFragmentArgs {
      val __postId : Long?
      if (savedStateHandle.contains("postId")) {
        __postId = savedStateHandle["postId"]
        if (__postId == null) {
          throw IllegalArgumentException("Argument \"postId\" of type long does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"postId\" is missing and does not have an android:defaultValue")
      }
      return PostDetailFragmentArgs(__postId)
    }
  }
}
