package com.example.expensemanager.domain.usecase

import com.example.expensemanager.data.datastore.UserPreference
import javax.inject.Inject

class SaveUserUseCase @Inject constructor(
    private val pref: UserPreference
) {
    suspend operator fun invoke(username: String, password: String) {
        pref.saveUser(username, password)
    }
}
