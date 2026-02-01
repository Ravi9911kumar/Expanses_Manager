package com.example.expensemanager.di

import android.content.Context
import com.example.expensemanager.data.datastore.UserPreference
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.Provides
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UserPrefModule {

    @Provides
    @Singleton
    fun provideUserPreference(
        @ApplicationContext context: Context
    ): UserPreference = UserPreference(context)
}
