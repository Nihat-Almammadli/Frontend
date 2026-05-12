package com.catolog.app.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.catolog.app.R
import com.catolog.app.databinding.FragmentRegisterBinding
import com.catolog.app.util.Resource
import com.catolog.app.util.hide
import com.catolog.app.util.show
import com.catolog.app.util.toast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AuthViewModel by viewModels()

    private var selectedRole = "FEEDER"

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        updateRoleSelection()

        binding.cardFeeder.setOnClickListener {
            selectedRole = "FEEDER"
            updateRoleSelection()
        }

        binding.cardFollower.setOnClickListener {
            selectedRole = "FOLLOWER"
            updateRoleSelection()
        }

        binding.btnRegister.setOnClickListener {
            val email    = binding.etEmail.text.toString().trim()
            val username = binding.etUsername.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirm  = binding.etConfirmPassword.text.toString()

            when {
                email.isEmpty() || username.isEmpty() || password.isEmpty() ->
                    toast("Bütün sahələri doldurun")
                password != confirm ->
                    toast("Şifrələr uyğun deyil")
                password.length < 8 ->
                    toast("Şifrə ən az 8 simvol olmalıdır")
                else -> viewModel.register(email, username, password, selectedRole)
            }
        }

        binding.tvGoToLogin.setOnClickListener {
            findNavController().navigate(R.id.action_register_to_login)
        }

        viewModel.authState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is Resource.Loading -> {
                    binding.progressBar.show()
                    binding.btnRegister.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    findNavController().navigate(R.id.action_register_to_home)
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.btnRegister.isEnabled = true
                    toast(state.message)
                }
            }
        }
    }

    private fun updateRoleSelection() {
        val isFeeder = selectedRole == "FEEDER"
        binding.cardFeeder.strokeWidth   = if (isFeeder) 3 else 0
        binding.cardFollower.strokeWidth = if (!isFeeder) 3 else 0
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
