package com.catolog.app.ui.feed

import android.os.Bundle
import androidx.navigation.NavDirections
import com.catolog.app.R
import kotlin.Int
import kotlin.Long

public class FeedFragmentDirections private constructor() {
  private data class ActionFeedToPostDetail(
    public val postId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_feed_to_postDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("postId", this.postId)
        return result
      }
  }

  public companion object {
    public fun actionFeedToPostDetail(postId: Long): NavDirections = ActionFeedToPostDetail(postId)
  }
}
