/**
 * Velocity.kt file: defines the Velocity type.
 * Responsibility: Represent speed in X and Y, with random initial values.
 */

val VELOCITY_X = -6..6
const val VELOCITY_Y = 4

data class Velocity(
    val dx: Int = VELOCITY_X.random(),
    val dy: Int = VELOCITY_Y,
)


