package com.example.summery6.domain.repository
import com.example.summery6.domain.model.Workspace
interface WorkspaceRepository {
    suspend fun getWorkspaces(): List<Workspace>
}
