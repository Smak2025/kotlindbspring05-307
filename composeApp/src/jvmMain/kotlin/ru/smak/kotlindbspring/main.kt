package ru.smak.kotlindbspring

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.springframework.boot.WebApplicationType
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.builder.SpringApplicationBuilder
import org.springframework.context.ConfigurableApplicationContext
import ru.smak.kotlindbspring.database.PostService
import ru.smak.kotlindbspring.database.UserService

@SpringBootApplication
class DesktopApp

fun main() = application {
    val context: ConfigurableApplicationContext = SpringApplicationBuilder(DesktopApp::class.java)
        .web(WebApplicationType.NONE)
        .run()
    val userService = context.getBean(UserService::class.java)
    val postService = context.getBean(PostService::class.java)
    val viewModel = MainViewModel(userService, postService)
    Window(
        onCloseRequest = {
            viewModel.cleanup()      // Отменяем корутины
            context.close()          // Закрываем Spring (H2/PG пул)
            exitApplication()
        },
        title = "Social Network 05-307",
    ) {
        App(viewModel)
    }
}