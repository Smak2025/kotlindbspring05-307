package ru.smak.kotlindbspring

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.smak.kotlindbspring.database.User

@Composable
fun App(viewModel: MainViewModel) {
    val state = viewModel.state

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()){
            Row {
                Column(
                    modifier = Modifier.padding(8.dp).weight(1f),
                ) {
                    Text("👥 Пользователи", style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(8.dp))
                    LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        items(state.users, key = { it.id!! }) { user ->
                            UserRow(
                                user = user,
                                isSelected = state.selectedUserId == user.id,
                                onClick = {viewModel.selectUser(user.id)},
                            )
                        }
                    }
                    if (state.users.isEmpty()) {
                        Text(
                            "Нет пользователей. Зарегистрируйте первого.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Spacer(Modifier.height(16.dp))

                    // Форма регистрации
                    RegistrationForm(state, viewModel)

                }
                Column(
                    modifier = Modifier.padding(8.dp).weight(1f),
                ) {
                    Text("📬 Посты", style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(8.dp))
                    LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        items(state.posts, key = { it.id!! }) { post ->
                            PostRow(
                                content = post.content,
                                onClick = {}
                            )
                        }
                    }
                    if (state.posts.isEmpty()) {
                        Text(
                            "Пользователь еще ничего не написал",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Spacer(Modifier.height(16.dp))

                    // Форма регистрации
                    AddPostForm(state, viewModel)
                }
            }
        }
    }
}

@Composable
fun AddPostForm(state: MainUiState, vm: MainViewModel) {
    Text("📝 О чем вы сегодня думаете?", style = MaterialTheme.typography.titleMedium)
    Spacer(Modifier.height(4.dp))
    OutlinedTextField(
        value = state.content, onValueChange = vm::updateContent,
        label = { Text("Текст ваших мыслей") }, modifier = Modifier.fillMaxWidth()
    )
    Spacer(Modifier.height(8.dp))
    Button(
        onClick = vm::addPost,
        enabled = !state.isLoading,
        modifier = Modifier.fillMaxWidth()
    ) { Text(if (state.isLoading) "Создание..." else "Опубликовать") }
}

@Composable
fun PostRow(content: String, onClick: () -> Unit) {
    //val bgColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            //.background(bgColor)
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(content)
    }
}

@Composable
private fun UserRow(
    user: User,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bgColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .background(bgColor)
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("${user.login} (${user.email})")
//        if (isSelected) Icon(
//            Icons.Default.Check,
//            "Выбран", tint = MaterialTheme.colorScheme.primary
//        )
    }
}

@Composable
private fun RegistrationForm(
    state: MainUiState, vm: MainViewModel
) {
    Text("📝 Регистрация", style = MaterialTheme.typography.titleMedium)
    Spacer(Modifier.height(4.dp))
    OutlinedTextField(
        value = state.login, onValueChange = vm::updateLogin,
        label = { Text("Логин") }, modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = state.email, onValueChange = vm::updateEmail,
        label = { Text("Email") }, modifier = Modifier.fillMaxWidth()
    )
    Spacer(Modifier.height(8.dp))
    Button(
        onClick = vm::addUser,
        enabled = !state.isLoading,
        modifier = Modifier.fillMaxWidth()
    ) { Text(if (state.isLoading) "Создание..." else "Зарегистрировать") }
//
//    state.message?.let { msg ->
//        Text(msg, color = if (msg.startsWith("❌")) Color.Red else Color.Green, modifier = Modifier.padding(top = 4.dp))
//    }
}