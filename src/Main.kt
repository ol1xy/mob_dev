fun main() {

    // интерфейсы удобно использовать в коллекциях
    val figures: Array<Movable>
    val f: Transforming = Rect(4,3,4,2)
    f.rotate(RotateDirection.Clockwise, 3, -3)
    // переменной базового класса
//    val f: Figure = Rect(0,0,1,1)
//    val f2: Figure = Circle()

    println(f)
//    println(f2.area())

}