fun main() {
    val rect = Rect(4, 3, 4, 2)
    val square = Square(4, 3, 5)
    val circle = Circle(4, 3, 13)

    val transformingFigures: Array<Figure> = arrayOf(rect, square, circle)

    for (item in transformingFigures) {
        println("Init: $item")

        if (item is Movable) item.move(12, 2)
        println("After moving: $item")

        if (item is Transforming) {
            try {
                item.resize(0)
            } catch (e: IllegalArgumentException) {
                println("Error: ${e.message}")
            }

            item.rotate(RotateDirection.Clockwise, 3, -3)
            println("Clockwise rotated: $item")

            item.rotate(RotateDirection.CounterClockwise, 3, -3)
            println("Counter clockwise rotated: $item")

            item.resize(4)
            println("Zoomed: $item")
        }


    }
}