// сочетание определения класса и конструктора одновременно объявляет переменные и задаёт их значения
class Rect(var x: Int, var y: Int, var width: Int, var height: Int) : Movable, Figure(0), Transforming {
    var color: Int = -1 // при объявлении каждое поле нужно инициализировать
    init {
        require(width > 0 && height > 0) {"width and height can't be negative or zero"}
    }

    lateinit var name: String // значение на момент определения неизвестно (только для объектных типов)
    // дополнительный конструктор вызывает основной
    constructor(rect: Rect) : this(rect.x, rect.y, rect.width, rect.height)

    // нужно явно указывать, что вы переопределяете метод
    override fun move(dx: Int, dy: Int) {
        x += dx; y += dy
    }

    // для каждого класса area() определяется по-своему
    override fun area(): Float {
        return (width*height).toFloat() // требуется явное приведение к вещественному числу
    }

    override fun resize(zoom: Int) {
        requirePositiveZoom(zoom)
        width *= zoom
        height *= zoom
    }

    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        val (newX, newY) = rotatePoint(x, y, direction, centerX, centerY)
        x = newX
        y = newY

        val tmp = width
        width = height
        height = tmp

    }

    override fun toString(): String {
        return "Rect(x=$x, y=$y, width=$width, height=$height, area=${area()})"
    }
}