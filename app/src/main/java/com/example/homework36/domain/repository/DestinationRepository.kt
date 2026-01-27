package com.example.homework36.domain.repository
import com.example.homework36.domain.model.Destination

interface DestinationRepository {
    suspend fun getDestinations(): List<Destination>
}