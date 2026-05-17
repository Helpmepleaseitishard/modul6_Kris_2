package com.example.a6_2.domain.usecase

import com.example.a6_2.domain.entity.Laureate
import com.example.a6_2.domain.repository.NobelRepository

class GetLaureatesUseCase(
    private val repository: NobelRepository
) {
    suspend operator fun invoke(year: String?, category: String?): List<Laureate> {
        return repository.getLaureates(year, category)
    }
}