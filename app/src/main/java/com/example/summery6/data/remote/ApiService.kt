package com.example.summery6.data.remote
import com.example.summery6.data.model.WorkspaceDto
import retrofit2.http.GET
interface ApiService {
    @GET("v1/e3215354-6784-4bae-9bb9-25b39360971b")
    suspend fun getWorkspaces(): List<WorkspaceDto>
}