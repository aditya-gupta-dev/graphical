data class DisplayDimension(
    val width: Int,
    val height: Int
)

data class DisplayConfiguration(
    val vsync: Boolean = true,
    val fullscreen: Boolean = false,
)