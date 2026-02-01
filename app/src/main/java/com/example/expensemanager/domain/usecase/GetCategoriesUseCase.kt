package com.example.expensemanager.domain.usecase

import com.example.expensemanager.data.repository.CategoryRepository
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    operator fun invoke() = repository.getCategories()
}
