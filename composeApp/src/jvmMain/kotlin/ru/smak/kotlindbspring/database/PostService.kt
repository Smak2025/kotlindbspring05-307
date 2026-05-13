package ru.smak.kotlindbspring.database

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class PostService (
    private val postRepository: PostRepository
) {
    fun getPostsByAuthorId(id: Long): List<Post> = postRepository.findByAuthorIdOrderByAuthorId(id)

    @Transactional
    fun createPost(content: String, id: Long): Post {
        return postRepository.save(Post(content, id))
    }
}