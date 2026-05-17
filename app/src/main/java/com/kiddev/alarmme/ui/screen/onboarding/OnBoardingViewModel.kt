package com.kiddev.alarmme.ui.screen.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.kiddev.alarmme.data.datastore.AppPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OnBoardingViewModel(
    private val preferences: AppPreferences,
) : ViewModel() {

    val showSkip = preferences.showSkip
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    fun onOnboardingCompleted() {
        viewModelScope.launch {
            preferences.setShowSkip(true)
        }
    }
}

class OnBoardingViewModelFactory(
    private val preferences: AppPreferences,
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OnBoardingViewModel::class.java)) {
            return OnBoardingViewModel(preferences) as T
        }
        throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
    }
}
