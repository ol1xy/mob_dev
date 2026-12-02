import kotlin.math.PI

class Circle(var x: Int, var y: Int, var radius: Int): Figure(0) , Transforming, Movable {
    init {
        require(radius > 0) { "radius must be positive" }
    }

    override fun area(): Float {
        return  (PI * radius * radius).toFloat()
    }

    override fun resize(zoom: Int) {
        requirePositiveZoom(zoom)
        radius *= zoom
    }

    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        val (newX, newY) = rotatePoint(x, y, direction, centerX, centerY)
        x = newX
        y = newY
    }

    override fun move(dx: Int, dy: Int) {
        x += dx; y += dy
    }

    override fun toString(): String {
        return "Circle(x=$x, y=$y, radius=$radius, area=${area()})"
    }
}