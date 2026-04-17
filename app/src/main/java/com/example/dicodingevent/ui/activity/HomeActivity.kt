package com.example.dicodingevent.ui.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.dicodingevent.R
import com.example.dicodingevent.databinding.ActivityHomeBinding
import com.example.dicodingevent.setting.SettingPreferences
import com.example.dicodingevent.setting.dataStore
import com.example.dicodingevent.ui.fragment.FavoriteFragment
import com.example.dicodingevent.ui.fragment.HomeFragment
import com.example.dicodingevent.ui.fragment.FinishedFragment
import com.example.dicodingevent.ui.fragment.SettingFragment
import com.example.dicodingevent.ui.viewmodel.SettingVIewModelFactory
import com.example.dicodingevent.ui.viewmodel.SettingViewModel

class HomeActivity : AppCompatActivity() {

    private lateinit var binding : ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
//        theme
        val pref = SettingPreferences.getInstance(application.dataStore)
        val viewModel = ViewModelProvider(this, SettingVIewModelFactory(pref))[SettingViewModel::class.java]

        viewModel.getThemeSetting().observe(this) { isDarkMode ->
            if (isDarkMode) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        appbar
        setSupportActionBar(binding.topAppBar)

//        home

        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener {
            when(it.itemId){

                R.id.nav_home -> {
                    replaceFragment(HomeFragment())
                    supportActionBar?.title = "Upcoming"
                    true
                }

                R.id.nav_upcoming -> {
                    replaceFragment(FinishedFragment())
                    supportActionBar?.title = "Finished"
                    true
                }

                R.id.nav_favorite -> {
                    replaceFragment(FavoriteFragment())
                    supportActionBar?.title = "Favorite"
                    true
                }

                R.id.nav_setting -> {
                    replaceFragment(SettingFragment())
                    supportActionBar?.title = "Setting"
                    true
                }

                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}