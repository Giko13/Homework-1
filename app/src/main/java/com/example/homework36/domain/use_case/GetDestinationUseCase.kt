package com.example.homework36.domain.use_case
import com.example.homework36.domain.model.Destination
import com.example.homework36.domain.repository.DestinationRepository

class GetDestinationUseCase(private val repository: DestinationRepository) {
    suspend operator fun invoke(): List<Destination> = repository.getDestinations()
}