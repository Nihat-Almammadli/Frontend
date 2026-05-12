package com.catolog.app.ui.mission

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.catolog.app.databinding.FragmentAiCameraBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AICameraFragment : Fragment() {

    private var _binding: FragmentAiCameraBinding? = null
    private val binding get() = _binding!!

    private val args: AICameraFragmentArgs by navArgs()
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                selectedImageUri = it
                binding.ivPreview.setImageURI(it)
                binding.ivPreview.isVisible = true
                binding.tvPlaceholder.isVisible = false
                binding.ivPlaceholderIcon.isVisible = false
                binding.btnSubmit.isEnabled = true
            }
        }

    private val takePictureLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
            bitmap?.let {
                binding.ivPreview.setImageBitmap(it)
                binding.ivPreview.isVisible = true
                binding.tvPlaceholder.isVisible = false
                binding.ivPlaceholderIcon.isVisible = false
                binding.btnSubmit.isEnabled = true
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAiCameraBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
    }

    private fun setupUI() {
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        binding.btnCamera.setOnClickListener {
            takePictureLauncher.launch(null)
        }

        binding.btnGallery.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnSubmit.setOnClickListener {
            startAiVerification()
        }
    }

    private fun startAiVerification() {
        // Show AI scanning animation
        binding.groupPreSubmit.isVisible = false
        binding.groupVerifying.isVisible = true
        binding.btnSubmit.isEnabled = false

        // Simulate AI verification (replace with real API call)
        lifecycleScope.launch {
            // Step 1: Scanning
            binding.tvVerifyStatus.text = "📷 Foto analiz edilir..."
            binding.verifyProgress.progress = 25
            delay(1200)

            // Step 2: AI check
            binding.tvVerifyStatus.text = "🤖 AI yoxlaması..."
            binding.verifyProgress.progress = 60
            delay(1000)

            // Step 3: GPS verification
            binding.tvVerifyStatus.text = "📍 Yer doğrulanır..."
            binding.verifyProgress.progress = 85
            delay(800)

            // Step 4: Complete
            binding.verifyProgress.progress = 100
            showVerificationResult(success = true, score = 94)
        }
    }

    private fun showVerificationResult(success: Boolean, score: Int) {
        binding.groupVerifying.isVisible = false
        binding.groupResult.isVisible = true

        if (success) {
            binding.tvResultEmoji.text = "✅"
            binding.tvResultTitle.text = "Təsdiqləndi!"
            binding.tvResultSubtitle.text = "AI etibar xalı: $score% · Foto orijinaldır"
            binding.tvAiScore.text = "$score%"
            binding.btnConfirmResult.text = "Missiyaya qayıt"
            binding.btnConfirmResult.setOnClickListener {
                findNavController().navigateUp()
            }
        } else {
            binding.tvResultEmoji.text = "⚠️"
            binding.tvResultTitle.text = "Yenidən cəhd edin"
            binding.tvResultSubtitle.text = "AI etibar xalı: $score% · Foto aydın deyil"
            binding.tvAiScore.text = "$score%"
            binding.btnConfirmResult.text = "Yeni foto çək"
            binding.btnConfirmResult.setOnClickListener {
                binding.groupResult.isVisible = false
                binding.groupPreSubmit.isVisible = true
                binding.btnSubmit.isEnabled = false
                binding.ivPreview.isVisible = false
                binding.tvPlaceholder.isVisible = true
                binding.ivPlaceholderIcon.isVisible = true
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
