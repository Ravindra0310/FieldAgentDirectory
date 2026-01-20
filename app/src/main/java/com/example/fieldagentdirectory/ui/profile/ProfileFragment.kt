package com.example.fieldagentdirectory.ui.profile

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import coil.load
import coil.transform.CircleCropTransformation
import com.example.fieldagentdirectory.R
import com.example.fieldagentdirectory.databinding.FragmentProfileBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private val viewModel: ProfileViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentProfileBinding.bind(view)
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp() // Go back
        }

        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_settings -> {
                    findNavController().navigate(R.id.action_profile_to_settings)
                    true
                }
                else -> false
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.agent.collect { agent ->
                agent?.let {
                    binding.apply {
                        // Header
                        ivProfileLarge.load(it.imageUrl) { transformations(CircleCropTransformation()) }
                        tvFullName.text = it.firstName +" "+it.lastName
                        tvJobTitle.text = it.jobTitle

                        // Contact
                        tvEmail.text = "Email: ${it.email}"
                        tvPhone.text = "Phone: ${it.phone}"
                        tvAddress.text = "Address: ${it.address}"

// Work
                        tvDepartment.text = "Department: ${it.department}"
                        tvCompany.text = "Company: ${it.companyName}"
                        tvUniversity.text = "Alumni: ${it.university}"

// Financial
                        tvIban.text = "IBAN: ${it.bankIban}"
                        tvCrypto.text = "Crypto: ${it.cryptoWallet}"
                    }
                }
            }
        }
    }
}