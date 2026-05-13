package ru.smak.kotlindbspring.database

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class UserService(
    private val userRepository: UserRepository
) {
    fun findByLogin(login: String): User? = userRepository.findByLogin(login)

    @Transactional
    fun registerUser(login: String, email: String): User {
        return userRepository.save(User(login, email))
    }

    fun findAllUsers(): List<User> = userRepository.findAll()
}