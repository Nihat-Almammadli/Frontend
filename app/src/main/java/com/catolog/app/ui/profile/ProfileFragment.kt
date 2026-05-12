package com.catolog.app.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.catolog.app.R
import com.catolog.app.databinding.FragmentProfileBinding
import com.catolog.app.util.Resource
import com.catolog.app.util.hide
import com.catolog.app.util.show
import com.catolog.app.util.toast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnEditProfile.setOnClickListener {
            findNavController().navigate(R.id.action_profile_to_editProfile)
        }

        binding.btnLogout.setOnClickListener {
            viewModel.logout()
        }

        viewModel.profile.observe(viewLifecycleOwner) { state ->
            when (state) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    val user = state.data
                    binding.tvUsername.text     = "@${user.username}"
                    binding.tvDisplayName.text  = user.displayName
                    binding.tvMonthlyPoints.text = user.monthlyPoints.toString()
                    binding.tvLifetimePoints.text = user.lifetimePoints.toString()
                    binding.tvFollowers.text    = user.followerCount.toString()
                    binding.tvFollowing.text    = user.followingCount.toString()
                    binding.tvMissions.text     = user.missionCount.toString()

                    Glide.with(this)
                        .load(user.profilePhotoUrl)
                        .placeholder(R.drawable.ic_profile)
                        .circleCrop()
                        .into(binding.ivAvatar)
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    toast(state.message)
                }
            }
        }

        viewModel.logoutState.observe(viewLifecycleOwner) { loggedOut ->
            if (loggedOut) {
                findNavController().navigate(R.id.action_profile_to_login)
            }
        }

        viewModel.loadMyProfile()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
