package com.example.fieldagentdirectory.ui.settings

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.fieldagentdirectory.R
import com.example.fieldagentdirectory.databinding.FragmentSettingsBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SettingsFragment : Fragment(R.layout.fragment_settings) {

    private val viewModel: SettingsViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentSettingsBinding.bind(view)

        // Observe State
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isOfflineMode.collect { binding.switchOffline.isChecked = it }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isAutoRefresh.collect { binding.switchAutoRefresh.isChecked = it }
        }

        // Handle Inputs
        binding.switchOffline.setOnCheckedChangeListener { _, isChecked ->
            viewModel.toggleOfflineMode(isChecked)
        }
        binding.switchAutoRefresh.setOnCheckedChangeListener { _, isChecked ->
            viewModel.toggleAutoRefresh(isChecked)
        }
    }
}