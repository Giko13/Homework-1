package com.example.summery6.data.repository
import com.example.summery6.data.model.toDomain
import com.example.summery6.data.remote.RetrofitClient
import com.example.summery6.domain.model.Workspace
import com.example.summery6.domain.repository.WorkspaceRepository

class WorkspaceRepositoryImpl : WorkspaceRepository {
    override suspend fun getWorkspaces(): List<Workspace> {
        return RetrofitClient.api.getWorkspaces().map { it.toDomain() }
    }
}
