import org.lwjgl.glfw.GLFW.*
import org.lwjgl.glfw.GLFWErrorCallback
import org.lwjgl.opengl.GL
import org.lwjgl.opengl.GL11.*
import org.lwjgl.system.MemoryUtil.NULL

class Window(displayDimension: DisplayDimension, title: String, displayConfiguration: DisplayConfiguration) {
    private var window: Long = 0


    companion object {
        val defaultDisplayConfiguration: DisplayConfiguration = DisplayConfiguration(
            vsync = true
        )
        fun init(displayDimension: DisplayDimension, title: String, displayConfiguration: DisplayConfiguration? = defaultDisplayConfiguration): Optional<Window> {

            val window = Window(displayDimension, title, displayConfiguration!!)
            GLFWErrorCallback.createPrint(System.err).set()

            if (!glfwInit()) {
                return None
            }

            glfwDefaultWindowHints()
            glfwWindowHint(GLFW_RESIZABLE, GLFW_FALSE)
            glfwWindowHint(GLFW_VISIBLE, GLFW_TRUE)
            window.window = glfwCreateWindow(
                displayDimension.width,
                displayDimension.height,
                title,
                NULL,
                NULL
            )
            if (window.window == NULL){
                return None
            }
            glfwMakeContextCurrent(window.window)
            if(displayConfiguration.vsync) {
                glfwSwapInterval(1)
            } else {
                glfwSwapInterval(0)
            }
            GL.createCapabilities()
            return Some(window)
        }
    }

    fun getWindow() = this.window

    fun loop(gameLoop: () -> Unit) {
        while(!glfwWindowShouldClose(this.window)) {
            gameLoop()
        }
    }

    fun clean() {
        glfwDestroyWindow(this.window)
        glfwTerminate()
    }
}