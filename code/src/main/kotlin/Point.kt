/**
 * File Point.kt: defines the Point type and operations.*
 * Responsibility: Represent positions on the plane, with addition for movement.
 */

data class Point(var x: Int, var y: Int)

/**
 * It makes the add operations between positions
 */
operator fun Point.plus(v: Velocity) = Point(x + v.dx, y + v.dy)
