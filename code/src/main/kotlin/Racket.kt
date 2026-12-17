import pt.isel.canvas.*

/**
 * File Racket.kt: defines the Racket type and its movement and collision operations.
 * Responsibility: Manage racket position, detect collisions with balls and rendering.
 */

const val WIDTH = 90 // Racket's width
const val HEIGHT = 5 // Racket's height
const val HALF_WIDTH = WIDTH / 2 // Racket's half-height
const val RACKET_Y = MAX_Y - 50 // Racket's position on the board
val RACKET_LIMIT = (HALF_WIDTH..(MAX_X - HALF_WIDTH)) // Mouse's limits

const val DUSTY = 0xD8948E // Dusty color

val RACKET_EXT_LEFT = 0..10 // Zone -3 (width 10)
val RACKET_LEFT = RACKET_EXT_LEFT.last + 1..25 // Zone -1 (width 15)
val RACKET_RIGHT = 65..79 // Zone +1 (width 15)
val RACKET_EXT_RIGHT = RACKET_RIGHT.last + 1.. WIDTH // Zone +3 (width 10)

val EXT_ZONES_WIDTH = RACKET_EXT_LEFT.last // Extreme zone's racket's width
val MIDDLE_ZONE_WIDTH = EXT_ZONES_WIDTH + 5 // Middle zone's racket's width
const val ZONES_HEIGHT = (HEIGHT/2) + 1 // Mini-rackets' height


data class Racket(
    val positionX: Int,
    val width: Int,
    val height: Int,
)

/**
 * Moves the racket to a new x's position
 * @receiver The racket on which the x's position will be modified
 * @param mouseX the mouse's position on the x-axis
 * @return a new racket
 */
fun Racket.move(mouseX: Int): Racket {
    val newX = mouseX.coerceIn(RACKET_LIMIT)
    return copy(positionX = newX)
}

/**
 * Verify if the ball had collided with the racket
 * @receiver The racket on which the verification happens
 * @param ball The ball that will be verified
 * @return true if the ball hit the racket
 */
fun Racket.ballHit(ball: Ball): Boolean {
    if (ball.vel.dy <= 0) return false

    val racketHeight = RACKET_Y + HEIGHT // Racket's height

    val racketLeftEdge = positionX - HALF_WIDTH
    val racketRightEdge = positionX + HALF_WIDTH // Racket's edges

    val ballXLeft = ball.center.x - RADIUS
    val ballXRight = ball.center.x + RADIUS // Ball's on X
    val ballY = ball.center.y + RADIUS // Ball's on Y center

    return ballY in RACKET_Y..racketHeight &&
            ballXRight >= racketLeftEdge && ballXLeft <= racketRightEdge
}

/**
 * Draws the racket.
 * @receiver The canvas on which to draw the racket.
 * @param r The racket to be drawn.
 */
fun Canvas.draw(r: Racket) {
    drawRect(r.positionX - HALF_WIDTH, RACKET_Y, r.width, r.height, WHITE)

    drawRect(r.positionX - HALF_WIDTH, RACKET_Y, EXT_ZONES_WIDTH, ZONES_HEIGHT, RED)
    drawRect(r.positionX - HALF_WIDTH + EXT_ZONES_WIDTH, RACKET_Y, MIDDLE_ZONE_WIDTH,
        ZONES_HEIGHT, DUSTY)

    drawRect(r.positionX + HALF_WIDTH - EXT_ZONES_WIDTH, RACKET_Y, EXT_ZONES_WIDTH, ZONES_HEIGHT, RED)
    drawRect(r.positionX + HALF_WIDTH - (MIDDLE_ZONE_WIDTH + EXT_ZONES_WIDTH),
        RACKET_Y, MIDDLE_ZONE_WIDTH, ZONES_HEIGHT, DUSTY
    )
}

