package com.catolog.app.ui.feed

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.catolog.app.databinding.FragmentFeedBinding
import com.catolog.app.util.Resource
import com.catolog.app.util.hide
import com.catolog.app.util.show
import com.catolog.app.util.toast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FeedFragment : Fragment() {

    private var _binding: FragmentFeedBinding? = null
    private val binding get() = _binding!!
    private val viewModel: FeedViewModel by viewModels()
    private val adapter = FeedAdapter(
        onPostClick = { post ->
            val action = FeedFragmentDirections.actionFeedToPostDetail(post.id)
            findNavController().navigate(action)
        },
        onLikeClick = { post ->
            viewModel.toggleLike(post.id, post.isLiked)
        }
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFeedBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvFeed.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFeed.adapter = adapter

        binding.swipeRefresh.setOnRefreshListener { viewModel.loadFeed() }

        viewModel.feed.observe(viewLifecycleOwner) { state ->
            binding.swipeRefresh.isRefreshing = false
            when (state) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    adapter.submitList(state.data)
                    if (state.data.isEmpty()) binding.tvEmpty.show() else binding.tvEmpty.hide()
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    toast(state.message)
                }
            }
        }

        viewModel.loadFeed()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
