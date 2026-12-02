class Square(var x: Int, var y: Int, var side: Int) : Movable, Figure(0), Transforming  {
    init {
        require(side > 0) { "side can't be negative or zero" }
    }

    override fun move(dx: Int, dy: Int) {
        x += dx; y += dy
    }

    override fun area(): Float {
        return (side*side).toFloat()
    }

    override fun resize(zoom: Int) {
        requirePositiveZoom(zoom)
        side *= zoom
    }

    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        val (newX, newY) = rotatePoint(x, y, direction, centerX, centerY)
        x = newX
        y = newY
    }

    override fun toString(): String {
        return "Square(x=$x, y=$y, side=$side, area=${area()})"
    }
}