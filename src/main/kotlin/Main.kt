import org.lwjgl.glfw.GLFW.*
import org.lwjgl.opengl.GL11.*
import kotlin.random.Random

object Main {
    @JvmStatic
    fun main(args: Array<String>) {

        println("passed args: ${args.size}")

        val window: Optional<Window> = Window.init(
            displayDimension = DisplayDimension(
                width = 800,
                height = 600
            ),
            title = "Kotlin Game"
        )

        val color = Random(0)
        when (window) {
            None -> {
                println("exiting safely")
            }
            is Some -> {
                window.value.loop {
                    glClear(GL_COLOR_BUFFER_BIT or GL_DEPTH_BUFFER_BIT)
                    glClearColor(
                        color.nextFloat(),
                        color.nextFloat(),
                        color.nextFloat(),
                        1f
                    )
                    glfwSwapBuffers(window.value.getWindow())
                    glfwPollEvents()
                }

                window.value.clean()
            }
        }
    }
}