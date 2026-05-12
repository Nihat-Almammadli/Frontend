package com.catolog.app.ui.feed

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.catolog.app.R
import com.catolog.app.databinding.FragmentPostDetailBinding
import com.catolog.app.util.Resource
import com.catolog.app.util.hide
import com.catolog.app.util.show
import com.catolog.app.util.toast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PostDetailFragment : Fragment() {

    private var _binding: FragmentPostDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: FeedViewModel by viewModels()
    private val args: PostDetailFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPostDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener { findNavController().popBackStack() }

        viewModel.postDetail.observe(viewLifecycleOwner) { state ->
            when (state) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    val post = state.data
                    binding.tvUsername.text = post.user.username
                    binding.tvMissionTitle.text = post.missionTitle
                    binding.tvPoints.text = "+${post.pointsEarned} xal"
                    binding.tvLikeCount.text = "${post.likeCount} bəyənmə"
                    binding.tvCommentCount.text = "${post.commentCount} şərh"
                    post.caption?.let { binding.tvCaption.text = it } ?: binding.tvCaption.hide()

                    Glide.with(this)
                        .load(post.photoUrl)
                        .centerCrop()
                        .into(binding.ivPostPhoto)

                    Glide.with(this)
                        .load(post.user.profilePhotoUrl)
                        .placeholder(R.drawable.ic_profile)
                        .circleCrop()
                        .into(binding.ivAvatar)

                    binding.btnLike.isSelected = post.isLiked
                    binding.btnLike.setOnClickListener {
                        viewModel.toggleLike(post.id, post.isLiked)
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    toast(state.message)
                }
            }
        }

        viewModel.loadPostDetail(args.postId)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
