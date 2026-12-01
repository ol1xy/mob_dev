interface Transforming {
    fun resize(zoom: Int)
    // TODO: величивает фигуру, не перемещая, с сохранением пропорций

    fun rotate(direction: RotateDirection, centerX: Int, centerY: Int)
    // TODO: поворот фигуры вокруг точки (centerX, centerY) на 90 градусов
}

enum class RotateDirection {
    // направление вращения фигуры на 90 градусов
    Clockwise, CounterClockwise
}

internal fun rotatePoint(x: Int, y: Int, direction: RotateDirection, centerX: Int, centerY: Int): Pair<Int, Int> {
    val dx = x - centerX
    val dy = y - centerY
    return when (direction) {
        RotateDirection.Clockwise -> (centerX + dy) to (centerY - dx)
        RotateDirection.CounterClockwise -> (centerX - dy) to (centerY + dx)
    }
}

internal fun requirePositiveZoom(zoom: Int) {
    require(zoom > 0) { "Zoom must be positive, zoom now = $zoom" }
}