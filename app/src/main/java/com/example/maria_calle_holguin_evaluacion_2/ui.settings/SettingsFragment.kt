package com.example.maria_calle_holguin_evaluacion_2.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.maria_calle_holguin_evaluacion_2.databinding.FragmentSettingsBinding
import com.example.maria_calle_holguin_evaluacion_2.ui.viewmodel.SettingsViewModel
import kotlinx.coroutines.launch

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val settingsVM: SettingsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, s: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewLifecycleOwner.lifecycleScope.launch {
            settingsVM.allowDeleteOnHome.collect { allow ->
                binding.switchDelete.isChecked = allow
            }
        }

        binding.switchDelete.setOnCheckedChangeListener { _, isChecked ->
            settingsVM.setAllowDelete(isChecked)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}