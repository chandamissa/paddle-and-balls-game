import pt.isel.canvas.*

/**
 * File Game.kt: defines the Game type and functions related to the global game state.
 * Responsibility: Aggregate field, balls, and racket, with functions for initialization, verification, and adding balls.
 */

data class Game(
    val area: Area,
    val balls: List<Ball>,
    val racket: Racket,
)

/**
 * Generates the initial state of the game: default area, empty list of balls, centered racket.
 */
fun generateGame() = Game(
    area = Area(),
    balls = emptyList(),
    racket = Racket(MAX_X / 2, WIDTH, HEIGHT)
)

/**
 * Verify the ball in game, if it's on the area or not and if it's colliding with the racket.
 * @receiver The game where the balls need to be introduced
 * @return The game with the new list of balls.
 */
fun Game.moveBall(): Game? {
    if (balls.isEmpty()) return this
    val movedBalls = balls.map { it.move() }
    val filteredBalls = movedBalls.filter { !it.collideDown() }
    if (filteredBalls.isEmpty()) return null
    val bouncedBalls = filteredBalls.map { ball ->
        if (racket.ballHit(ball)) {
            ball.bounceOffRacket(racket)
        } else ball
    }
    return copy(balls = bouncedBalls)
}

/**
 * Adds a new ball to the game, appearing at the base with an initial downward speed.
 * @receiver The game where the balls need to be introduced
 */
fun Game.addBall() = copy(
        balls = balls + Ball(
            center = Point((RACKET_LIMIT.random()), MAX_Y),
            vel = Velocity(dx = VELOCITY_X.random(), dy = -VELOCITY_Y)
        )
    )

/**
 * Draws the game's area, balls and racket
 * @receiver The canvas on which to draw the game's elements.
 * @param game The game where the elements should be drawn.
 */
fun Canvas.draw(game: Game) {
    draw(game.racket)
    game.balls.forEach { draw(it) }
    drawText(MAX_X / 2 - 4, MAX_Y - 2, "${game.balls.size}", WHITE)
}

/**
 * Verify if the game is over.
 * @receiver The game on which the verification will be made.
 * @param game The game where the elements should be drawn.
 */
fun Game.gameisOver(arena: Canvas, game: Game): Game {
    val gameNull: Game? = moveBall()
    var game1 = game
    if (gameNull == null) {
            arena.close()
    } else {
        game1 = gameNull
    }
    return game1
}
