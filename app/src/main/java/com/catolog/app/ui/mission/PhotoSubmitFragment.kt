package com.catolog.app.ui.mission

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.catolog.app.databinding.FragmentPhotoSubmitBinding
import com.catolog.app.util.Resource
import com.catolog.app.util.hide
import com.catolog.app.util.show
import com.catolog.app.util.toast
import dagger.hilt.android.AndroidEntryPoint
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
//Backend
@AndroidEntryPoint
class PhotoSubmitFragment : Fragment() {

    private var _binding: FragmentPhotoSubmitBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MissionViewModel by viewModels()
    private val args: PhotoSubmitFragmentArgs by navArgs()
    private var photoUri: Uri? = null

    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) photoUri?.let { binding.ivPreview.setImageURI(it); binding.btnSubmit.show() }
    }

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { photoUri = it; binding.ivPreview.setImageURI(it); binding.btnSubmit.show() }
    }

    private val permissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) launchCamera() else toast("Kamera icazəsi verilmədi")
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPhotoSubmitBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvStepTitle.text = args.stepTitle
        binding.tvStepNum.text = "Addım ${args.stepIndex + 1}"

        binding.btnCamera.setOnClickListener {
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
                launchCamera()
            } else {
                permissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }

        binding.btnGallery.setOnClickListener { galleryLauncher.launch("image/*") }

        binding.btnBack.setOnClickListener { findNavController().popBackStack() }

        binding.btnSubmit.setOnClickListener { submitPhoto() }

        viewModel.photoResult.observe(viewLifecycleOwner) { state ->
            when (state) {
                is Resource.Loading -> {
                    binding.progressBar.show()
                    binding.btnSubmit.isEnabled = false
                    binding.tvResult.hide()
                }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    binding.btnSubmit.isEnabled = true
                    val result = state.data
                    if (result.passed) {
                        if (result.missionCompleted) {
                            binding.tvResult.text = "🎉 Missiya tamamlandı! +${result.pointsEarned} xal qazandınız"
                            binding.tvResult.setTextColor(ContextCompat.getColor(requireContext(), com.catolog.app.R.color.green))
                            binding.tvResult.show()
                            binding.btnNext.show()
                            binding.btnNext.text = "Missiyalara qayıt"
                            binding.btnNext.setOnClickListener { findNavController().popBackStack(com.catolog.app.R.id.missionListFragment, false) }
                        } else {
                            binding.tvResult.text = "✓ Addım tamamlandı! Növbəti addıma keçin"
                            binding.tvResult.setTextColor(ContextCompat.getColor(requireContext(), com.catolog.app.R.color.green))
                            binding.tvResult.show()
                            binding.btnNext.show()
                            binding.btnNext.text = "Növbəti addım"
                            binding.btnNext.setOnClickListener {
                                val nextIdx = args.stepIndex + 1
                                findNavController().navigate(
                                    PhotoSubmitFragmentDirections.actionPhotoSubmitSelf(
                                        args.missionId, nextIdx, "Addım ${nextIdx + 1}"
                                    )
                                )
                            }
                        }
                    } else {
                        binding.tvResult.text = "✗ ${result.reason}\nQalan cəhd: ${result.attemptsLeft}"
                        binding.tvResult.setTextColor(ContextCompat.getColor(requireContext(), com.catolog.app.R.color.red))
                        binding.tvResult.show()
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.btnSubmit.isEnabled = true
                    toast(state.message)
                }
            }
        }
    }

    private fun launchCamera() {
        val imageFile = File(requireContext().cacheDir, "mission_photo_${System.currentTimeMillis()}.jpg")
        photoUri = FileProvider.getUriForFile(requireContext(), "${requireContext().packageName}.fileprovider", imageFile)
        cameraLauncher.launch(photoUri)
    }

    private fun submitPhoto() {
        val uri = photoUri ?: run { toast("Əvvəlcə foto çəkin"); return }
        val stream = requireContext().contentResolver.openInputStream(uri) ?: return
        val file = File(requireContext().cacheDir, "upload_${System.currentTimeMillis()}.jpg")
        file.outputStream().use { stream.copyTo(it) }
        val requestBody = file.asRequestBody("image/jpeg".toMediaType())
        val part = MultipartBody.Part.createFormData("photo", file.name, requestBody)
        viewModel.submitPhoto(args.missionId, args.stepIndex, part)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
