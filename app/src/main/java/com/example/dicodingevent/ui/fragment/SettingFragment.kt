package com.example.dicodingevent.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import com.example.dicodingevent.R
import com.example.dicodingevent.databinding.FragmentSettingBinding
import com.example.dicodingevent.setting.SettingPreferences
import com.example.dicodingevent.setting.dataStore
import com.example.dicodingevent.ui.viewmodel.SettingVIewModelFactory
import com.example.dicodingevent.ui.viewmodel.SettingViewModel
import com.example.dicodingevent.ui.viewmodel.ViewModelFactory


class SettingFragment : Fragment() {

//    binding
    private var _binding : FragmentSettingBinding ?= null
    private val binding get() = _binding!!

    private lateinit var settingViewModel: SettingViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentSettingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val pref = SettingPreferences.getInstance(requireContext().dataStore)
        val factory = SettingVIewModelFactory(pref)

        settingViewModel = ViewModelProvider(this, factory)
            .get(SettingViewModel::class.java)



        settingViewModel.getThemeSetting().observe(viewLifecycleOwner) { isDarkMode ->
            if (isDarkMode) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                binding.switchTheme.isChecked = true
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                binding.switchTheme.isChecked = false
            }
        }

        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            settingViewModel.saveThemeSetting(isChecked)
        }

    }


}