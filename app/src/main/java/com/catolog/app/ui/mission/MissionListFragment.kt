package com.catolog.app.ui.mission

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.catolog.app.R
import com.catolog.app.databinding.FragmentMissionListBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MissionListFragment : Fragment() {

    private var _binding: FragmentMissionListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MissionViewModel by viewModels()
    private lateinit var adapter: MissionAdapter

    private val filters = listOf(
        null to "Hamısı",
        "AVAILABLE" to "Mövcud",
        "ACTIVE" to "Aktiv",
        "FEEDING" to "Qidalandırma",
        "HEALTH" to "Sağlamlıq",
        "COLONY" to "Koloniya",
        "EMERGENCY" to "Fövqəladə"
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMissionListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupFilterPills()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = MissionAdapter { mission ->
            val action = MissionListFragmentDirections
                .actionMissionListToMissionDetail(mission.id)
            findNavController().navigate(action)
        }
        binding.rvMissions.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@MissionListFragment.adapter
            setHasFixedSize(false)
        }
    }

    private fun setupFilterPills() {
        filters.forEach { (key, label) ->
            val pill = layoutInflater.inflate(
                R.layout.view_filter_pill, binding.filterPillsContainer, false
            ) as TextView
            pill.text = label
            pill.setOnClickListener {
                viewModel.setFilter(key)
                updatePillSelection(key)
            }
            binding.filterPillsContainer.addView(pill)
        }
        // Activate "All" by default
        updatePillSelection(null)
    }

    private fun updatePillSelection(activeKey: String?) {
        for (i in 0 until binding.filterPillsContainer.childCount) {
            val pill = binding.filterPillsContainer.getChildAt(i) as TextView
            val (key, _) = filters[i]
            val isActive = key == activeKey
            pill.setTextColor(
                ContextCompat.getColor(
                    requireContext(),
                    if (isActive) R.color.white else R.color.ink_60
                )
            )
            pill.setBackgroundResource(
                if (isActive) R.drawable.pill_tab_active else R.drawable.pill_tab_inactive
            )
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    viewModel.filteredMissions.collect { missions ->
                        adapter.submitList(missions)
                        binding.emptyState.isVisible = missions.isEmpty()
                        binding.rvMissions.isVisible = missions.isNotEmpty()
                    }
                }

                launch {
                    viewModel.activeMission.collect { active ->
                        binding.heroContainer.isVisible = active != null
                        // Hero card would be bound here via ViewBinding sub-include
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
