const val GLFW_FALSE = 0
const val GLFW_TRUE = 1

sealed interface Optional<out T> {
    fun isSome(): Boolean
    fun isNone(): Boolean = !isSome()
}

data class Some<T>(val value: T): Optional<T> {
    override fun isSome() = true
}

object None: Optional<Nothing> {
    override fun isSome() = false
}

