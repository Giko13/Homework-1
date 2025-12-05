package com.homework27.domain.usecase
import com.homework27.domain.repository.UserRepository
import javax.inject.Inject
class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    operator fun invoke() = repository.getUsers()
}
