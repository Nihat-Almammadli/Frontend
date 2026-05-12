package com.catolog.app.ui.feed

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.catolog.app.R
import com.catolog.app.data.model.FeedPost
import com.catolog.app.databinding.ItemFeedPostBinding

class FeedAdapter(
    private val onPostClick: (FeedPost) -> Unit,
    private val onLikeClick: (FeedPost) -> Unit
) : ListAdapter<FeedPost, FeedAdapter.ViewHolder>(DIFF) {

    inner class ViewHolder(private val binding: ItemFeedPostBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(post: FeedPost) {
            binding.tvUsername.text    = post.user.username
            binding.tvMissionTitle.text = post.missionTitle
            binding.tvPoints.text      = "+${post.pointsEarned} xal"
            binding.tvLikeCount.text   = post.likeCount.toString()
            binding.tvCommentCount.text = post.commentCount.toString()

            Glide.with(binding.root)
                .load(post.photoUrl)
                .centerCrop()
                .into(binding.ivPostPhoto)

            Glide.with(binding.root)
                .load(post.user.profilePhotoUrl)
                .placeholder(R.drawable.ic_profile)
                .circleCrop()
                .into(binding.ivAvatar)

            binding.btnLike.isSelected = post.isLiked
            binding.btnLike.setOnClickListener { onLikeClick(post) }
            binding.root.setOnClickListener { onPostClick(post) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(ItemFeedPostBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<FeedPost>() {
            override fun areItemsTheSame(a: FeedPost, b: FeedPost) = a.id == b.id
            override fun areContentsTheSame(a: FeedPost, b: FeedPost) = a == b
        }
    }
}
