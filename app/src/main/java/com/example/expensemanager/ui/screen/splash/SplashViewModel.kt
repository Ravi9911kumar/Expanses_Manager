package com.example.expensemanager.ui.screen.splash

import androidx.lifecycle.ViewModel
import com.example.expensemanager.data.datastore.UserPreference
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val userPreference: UserPreference
) : ViewModel() {

    val isUserSetup: Boolean = runBlocking {
        userPreference.isUserSetup.first()
    }
}
