fun main() {

    // интерфейсы удобно использовать в коллекциях
    val figures: Array<Movable>
    val f: Transforming = Rect(4,3,4,2)
    f.rotate(RotateDirection.Clockwise, 3, -3)

    val c: Circle = Circle(4,3, 13)
    c.rotate(RotateDirection.Clockwise, 3, -3)

    val s: Square = Square(4, 3, 5)
    s.rotate(RotateDirection.Clockwise, 3, -3)
    println(f)
    println(c)
    println(s)
//    println(f2.area())

}