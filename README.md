# Figures

Практическая работа по ООП на Kotlin на основе проекта [ipetrushin/Figures](https://github.com/ipetrushin/Figures).

## Что реализовано

- Классы **`Rect`**, **`Square`** и **`Circle`** наследуются от абстрактного класса **`Figure`** (`area(): Float`) и реализуют интерфейсы **`Movable`** (`move(dx, dy)`) и **`Transforming`** (`resize(zoom)`, `rotate(direction, centerX, centerY)`).
- В `Transforming.kt` вынесена общая математика поворота точки вокруг произвольного центра `(centerX, centerY)` на 90° (`rotatePoint`) и валидация положительного коэффициента масштабирования (`requirePositiveZoom`).
- В `Rect` при повороте на 90° дополнительно меняются местами `width` и `height`.
- В `Main.kt` продемонстрирована полиморфная работа с коллекцией `Array<Figure>`, проверка перемещения, поворота по часовой и против часовой стрелки, масштабирования и обработки невалидного `zoom <= 0`.

## Демонстрация работы (`Main.kt`)
Output:

```text
C:\Users\ol1xy\.jdks\ms-17.0.19\bin\java.exe "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.4\lib\idea_rt.jar=62043" -Dfile.encoding=UTF-8 -classpath "C:\Users\ol1xy\3_course\ISU\mob_dev\Figures\out\production\Figure;C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.4\plugins\Kotlin\kotlinc\lib\kotlin-stdlib.jar;C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.4\plugins\Kotlin\kotlinc\lib\kotlin-reflect.jar;C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.4\plugins\Kotlin\kotlinc\lib\kotlin-test.jar;C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.4\plugins\Kotlin\kotlinc\lib\kotlin-stdlib-jdk7.jar;C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.4\plugins\Kotlin\kotlinc\lib\kotlin-stdlib-jdk8.jar" MainKt
Init: Rect(x=4, y=3, width=4, height=2, area=8.0)
After moving: Rect(x=16, y=5, width=4, height=2, area=8.0)
Error: Zoom must be positive, zoom now = 0
Clockwise rotated: Rect(x=11, y=-16, width=2, height=4, area=8.0)
Counter clockwise rotated: Rect(x=16, y=5, width=4, height=2, area=8.0)
Zoomed: Rect(x=16, y=5, width=16, height=8, area=128.0)
Init: Square(x=4, y=3, side=5, area=25.0)
After moving: Square(x=16, y=5, side=5, area=25.0)
Error: Zoom must be positive, zoom now = 0
Clockwise rotated: Square(x=11, y=-16, side=5, area=25.0)
Counter clockwise rotated: Square(x=16, y=5, side=5, area=25.0)
Zoomed: Square(x=16, y=5, side=20, area=400.0)
Init: Circle(x=4, y=3, radius=13, area=530.92914)
After moving: Circle(x=16, y=5, radius=13, area=530.92914)
Error: Zoom must be positive, zoom now = 0
Clockwise rotated: Circle(x=11, y=-16, radius=13, area=530.92914)
Counter clockwise rotated: Circle(x=16, y=5, radius=13, area=530.92914)
Zoomed: Circle(x=16, y=5, radius=52, area=8494.866)

Process finished with exit code 0
```
