import pt.isel.canvas.*

/**
 * Simple canvas-based application that allows playing an arkanoid without the blocks.
 */

const val FRAME_RATE = 10
const val TIMER = 5000

fun main() {
    onStart {
        var game = generateGame()
        val arena = Canvas(game.area.width, game.area.height, game.area.color)

        arena.onMouseMove { me ->
            game = game.copy(racket = game.racket.move(me.x))
        }

        arena.onTimeProgress(FRAME_RATE) {
            arena.erase()
            game = game.gameisOver(arena, game)
            arena.draw(game)
        }

        arena.onTimeProgress(TIMER) {
            game = game.addBall()
        }
    }
    onFinish {
    }
}



