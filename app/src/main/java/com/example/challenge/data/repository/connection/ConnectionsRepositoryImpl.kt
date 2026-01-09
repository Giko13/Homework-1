package com.example.challenge.data.repository.connection

import com.example.challenge.data.common.HandleResponse
import com.example.challenge.data.common.Resource
import com.example.challenge.data.mapper.connection.toDomain
import com.example.challenge.data.service.connection.ConnectionsService
import com.example.challenge.domain.model.connection.GetConnection
import com.example.challenge.domain.repository.connection.ConnectionsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ConnectionsRepositoryImpl @Inject constructor(
    private val connectionsService: ConnectionsService,
    private val handleResponse: HandleResponse,
) : ConnectionsRepository {

    override fun getConnections(): Flow<Resource<List<GetConnection>>> {
        return handleResponse.safeApiCall {
            connectionsService.getConnections()
        }.map { resource ->
            when (resource) {
                is Resource.Success -> Resource.Success(resource.data.map { it.toDomain() })
                is Resource.Error -> Resource.Error(resource.errorMessage)
                is Resource.Loading -> Resource.Loading(resource.loading)
            }
        }
    }
}