package com.catolog.app.ui.profile

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.catolog.app.R
import com.catolog.app.databinding.FragmentEditProfileBinding
import com.catolog.app.util.Resource
import com.catolog.app.util.hide
import com.catolog.app.util.show
import com.catolog.app.util.toast
import dagger.hilt.android.AndroidEntryPoint
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

@AndroidEntryPoint
class EditProfileFragment : Fragment() {

    private var _binding: FragmentEditProfileBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ProfileViewModel by viewModels()
    private var selectedPhotoUri: Uri? = null

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            selectedPhotoUri = it
            Glide.with(this).load(it).circleCrop().into(binding.ivAvatar)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentEditProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener { findNavController().popBackStack() }

        binding.ivAvatar.setOnClickListener { galleryLauncher.launch("image/*") }

        binding.btnSave.setOnClickListener {
            val name = binding.etDisplayName.text.toString().trim()
            if (name.isEmpty()) { toast("Ad daxil edin"); return@setOnClickListener }

            val photoPart: MultipartBody.Part? = selectedPhotoUri?.let { uri ->
                val stream = requireContext().contentResolver.openInputStream(uri) ?: return@let null
                val file = File(requireContext().cacheDir, "avatar_${System.currentTimeMillis()}.jpg")
                file.outputStream().use { stream.copyTo(it) }
                val requestBody = file.asRequestBody("image/jpeg".toMediaType())
                MultipartBody.Part.createFormData("photo", file.name, requestBody)
            }

            viewModel.updateProfile(name, photoPart)
        }

        viewModel.updateState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is Resource.Loading -> { binding.progressBar.show(); binding.btnSave.isEnabled = false }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    toast("Profil yeniləndi")
                    findNavController().popBackStack()
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.btnSave.isEnabled = true
                    toast(state.message)
                }
            }
        }

        viewModel.loadMyProfile()
        viewModel.profile.observe(viewLifecycleOwner) { state ->
            if (state is Resource.Success) {
                binding.etDisplayName.setText(state.data.displayName)
                Glide.with(this)
                    .load(state.data.profilePhotoUrl)
                    .placeholder(R.drawable.ic_profile)
                    .circleCrop()
                    .into(binding.ivAvatar)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
