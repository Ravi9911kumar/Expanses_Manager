package com.example.expensemanager.domain.usecase

import com.example.expensemanager.data.datastore.UserPreference
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class IsUserSetupUseCase @Inject constructor(
    private val pref: UserPreference
) {
    operator fun invoke(): Flow<Boolean> = pref.isUserSetup
}
