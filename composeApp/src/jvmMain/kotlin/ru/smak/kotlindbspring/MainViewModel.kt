package ru.smak.kotlindbspring

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import ru.smak.kotlindbspring.database.Post
import ru.smak.kotlindbspring.database.PostService
import ru.smak.kotlindbspring.database.User
import ru.smak.kotlindbspring.database.UserService

data class MainUiState(
    val login: String = "",
    val email: String = "",
    val content: String = "",
    val users: List<User> = emptyList(),
    val posts: List<Post> = emptyList(),
    val selectedUserId: Long? = null,
    val isLoading: Boolean = false,
)

class MainViewModel(
    private val userService: UserService,
    private val postService: PostService,
) {
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    var state by mutableStateOf(MainUiState())
        private set

    init {
        loadUsers()
    }

    // Обновление полей ввода
    fun updateLogin(v: String) { state = state.copy(login = v) }
    fun updateEmail(v: String) { state = state.copy(email = v) }
    fun updateContent(v: String) { state = state.copy(content = v) }

    fun loadUsers(){
        scope.launch {
            try{
                state = state.copy(
                    users = userService.findAllUsers(),
                    isLoading = false
                )
            } catch (e: Exception){
                state = state.copy(users = listOf(), isLoading = false)
                println(e.message)
            }
        }
    }

    fun addUser(){
        if (state.isLoading
            || state.login.isBlank()
            || state.email.isBlank())
            return
        scope.launch {
            state = state.copy( isLoading = true )
            try{
                userService.registerUser(state.login, state.email)
                loadUsers()
            } catch (e: Exception){
                println(e.message)
            }
        }
    }

    fun selectUser(userId: Long?){
        state = state.copy(selectedUserId = userId)
        userId?.let { loadPosts(it) }
    }

    fun loadPosts(id: Long){
        scope.launch {
            try{
                state = state.copy(
                    posts = postService.getPostsByAuthorId(id),
                    isLoading = false
                )
                println("Posts Updated")
                state.posts.forEach { post -> println(post) }
            } catch (e: Exception){
                state = state.copy(isLoading = false, posts = emptyList())
                println(e.message)
            }
        }
    }

    fun addPost(){
        val userId = state.selectedUserId
        if (state.isLoading
            || state.content.isBlank()
            || userId == null)
            return
        scope.launch {
            state = state.copy( isLoading = true )
            try{
                postService.createPost(state.content, userId)
                state.selectedUserId?.let{loadPosts(it)}
            } catch (e: Exception){
                println(e.message)
            }
        }
    }

    fun cleanup(){
        scope.cancel()
    }
}