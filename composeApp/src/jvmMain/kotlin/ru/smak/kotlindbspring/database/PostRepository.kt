package ru.smak.kotlindbspring.database

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PostRepository : JpaRepository<Post, Long> {
    fun findByAuthorIdOrderByAuthorId(userId: Long): List<Post>
}