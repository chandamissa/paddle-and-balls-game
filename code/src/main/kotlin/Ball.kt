import pt.isel.canvas.*
import kotlin.math.abs

/** File Ball.kt: defines the Ball type and its operations for movement, collision, and reflection.
 * Responsibility: Manage the ball's position, velocity, and interactions with edges and the racket.
 */

const val RADIUS = 7

data class Ball(
    val center: Point,
    val vel: Velocity,
)

/**
 * Verifies the ball's collision with the area's left border
 * @receiver The ball that collided or not
 * @param limit The limit to be compared
 */
fun Ball.collideLeft(limit: Int = 0) =
    vel.dx < 0 && center.x < limit + RADIUS

/**
 * Verifies the ball's collision with the area's right border
 * @receiver The ball that collided or not
 * @param limit The limit to be compared
 */
fun Ball.collideRight(limit: Int = MAX_X) =
    vel.dx > 0 && center.x > limit - RADIUS

/**
 * Verifies the collision with the area's upper's border
 * @receiver The ball that collided or not
 * @param limit The limit to be compared
 */
fun Ball.collideUp(limit: Int = 0) =
    vel.dy < 0 && center.y < limit + RADIUS

/**
 * Verifies if the ball it gets out by the base (without the racket)
 * @receiver The ball that collided or not
 * @param limit The limit to be compared
 */
fun Ball.collideDown(limit: Int = MAX_Y) =
    center.y > limit + RADIUS && vel.dy > 0

/**
 * It calculates the ball's bounce on the racket, based on the zones
 * @receiver The ball which on the bounce will be calculated
 * @param racket The racket on the area
 * @return A new velocity with the new dx and dy
 */
fun Ball.bounceOffRacket(racket: Racket): Ball {
    // Find the x's coordinate of the racket's left boarder
    val racketLeftEdge = racket.positionX - HALF_WIDTH

    // It calculates the balls relative's position to the racket (a value between 0 and 90)
    // This is the universal edge for the parameters
    val hitPosOnRacket = (center.x - racketLeftEdge)

    // It gives the new newDx depending on where the balls hits the racket
    val newDx = velCalc(hitPosOnRacket, vel.dx)
    return copy(vel = vel.copy(dx = newDx, dy = -abs(vel.dy)))
}

/**
 * Calculate the velocity on x-axis basing on the ball's hit on the racket
 * @param hitPosOnRacket The balls relative's position
 * @return The new x-axis's velocity
 */
private fun velCalc(hitPosOnRacket: Int, currentDx: Int) = when (hitPosOnRacket) {
    in RACKET_EXT_LEFT -> (currentDx - 3).coerceIn(VELOCITY_X)
    in RACKET_LEFT -> (currentDx - 1).coerceIn(VELOCITY_X)
    in RACKET_RIGHT -> (currentDx + 1).coerceIn(VELOCITY_X)
    in RACKET_EXT_RIGHT -> (currentDx + 3).coerceIn(VELOCITY_X)
    else -> currentDx.coerceIn(VELOCITY_X)  // Central, without change
}

/**
 * Moves the balls, applying symmetrical reflexions on the borders
 * @receiver The ball that will be reflected
 */
fun Ball.move(): Ball {
    val newVel = Velocity(
        dx = if (collideLeft() || collideRight()) -vel.dx else vel.dx,
        dy = if (collideUp()) -vel.dy else vel.dy
    )
    return copy(center = center + newVel, vel = newVel)
}

/**
 * Draws the ball on the canvas.
 * @receiver The canvas on which to draw the ball.
 * @param b The ball that should be drawn.
 */
fun Canvas.draw(b: Ball) {
    drawCircle(b.center.x, b.center.y, RADIUS, color = CYAN)
}