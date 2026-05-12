package com.catolog.app.ui.leaderboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.catolog.app.databinding.FragmentLeaderboardBinding
import com.catolog.app.util.Resource
import com.catolog.app.util.hide
import com.catolog.app.util.show
import com.catolog.app.util.toast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LeaderboardFragment : Fragment() {

    private var _binding: FragmentLeaderboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LeaderboardViewModel by viewModels()
    private val adapter = LeaderboardAdapter()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLeaderboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvLeaderboard.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLeaderboard.adapter = adapter

        binding.tabGroup.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (isChecked) {
                if (checkedId == binding.btnMonthly.id) viewModel.loadMonthly()
                else viewModel.loadAllTime()
            }
        }

        viewModel.monthly.observe(viewLifecycleOwner) { state ->
            when (state) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> { binding.progressBar.hide(); adapter.submitList(state.data) }
                is Resource.Error   -> { binding.progressBar.hide(); toast(state.message) }
            }
        }

        viewModel.allTime.observe(viewLifecycleOwner) { state ->
            when (state) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> { binding.progressBar.hide(); adapter.submitList(state.data) }
                is Resource.Error   -> { binding.progressBar.hide(); toast(state.message) }
            }
        }

        viewModel.loadMonthly()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
