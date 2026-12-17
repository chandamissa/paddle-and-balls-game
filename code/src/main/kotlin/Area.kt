import pt.isel.canvas.*

/**
 * File Area.kt: defines the Area type.* Responsibility: Represents the dimensions and color of the game area.
 */

const val MAX_X = 400
const val MAX_Y = 600

data class Area(
    val width: Int = MAX_X,
    val height: Int = MAX_Y,
    val color: Int = BLACK,
)

