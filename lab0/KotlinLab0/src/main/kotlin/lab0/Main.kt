package lab0

import kotlin.math.sqrt

fun main() {
    println("Лабораторная работа 0. Основы Kotlin")

    while (true) {
        printMenu()
        print("Выберите задание: ")

        when (readln().trim()) {
            "1" -> task1()
            "2" -> task2()
            "3" -> task3()
            "4" -> task4()
            "5" -> task5()
            "6" -> task6()
            "7" -> task7()
            "8" -> task8()
            "9" -> task9()
            "10" -> task10()
            "0" -> {
                println("Выход из программы.")
                return
            }
            else -> println("Ошибка: выберите номер задания от 0 до 10.")
        }

        println("\n----------------------------------------\n")
    }
}

fun printMenu() {
    println(
        """
        Меню:
        1  — сумма первой и последней цифры числа
        2  — ввод чисел до 0: количество, сумма, среднее
        3  — игра «Угадай число»
        4  — вывод первых n простых чисел
        5  — элементы массива, которые больше соседних
        6  — произведение, min и max элементов массива
        7  — решение квадратного уравнения
        8  — класс с одномерным массивом
        9  — класс Vector
        10 — наследование Vehicle
        0  — выход
        """.trimIndent()
    )
}

fun task1() {
    println("Задание 1. Сумма первой и последней цифры положительного числа")

    while (true) {
        print("Введите целое положительное число: ")
        val input = readln().trim()

        if (input.isNotEmpty() && input.all { it.isDigit() } && input != "0") {
            val firstDigit = input.first().digitToInt()
            val lastDigit = input.last().digitToInt()
            val sum = firstDigit + lastDigit

            println("Первая цифра: $firstDigit")
            println("Последняя цифра: $lastDigit")
            println("Сумма первой и последней цифры: $sum")
            return
        }

        println("Ошибка: нужно ввести целое положительное число больше 0.")
    }
}

fun task2() {
    println("Задание 2. Ввод чисел до 0")

    var count = 0
    var sum = 0.0

    while (true) {
        val number = readDouble("Введите число, 0 — завершить ввод: ")

        if (number == 0.0) {
            break
        }

        count++
        sum += number
    }

    if (count == 0) {
        println("Числа не были введены.")
    } else {
        val average = sum / count
        println("Количество введенных чисел: $count")
        println("Общая сумма: $sum")
        println("Среднее арифметическое: $average")
    }
}

fun task3() {
    println("Задание 3. Игра «Угадай число»")

    val secretNumber = (0..10).random()

    while (true) {
        val userNumber = readInt("Введите число от 0 до 10: ")

        when {
            userNumber > secretNumber -> println("Много")
            userNumber < secretNumber -> println("Мало")
            else -> {
                println("Угадал")
                return
            }
        }
    }
}

fun task4() {
    println("Задание 4. Первые n простых чисел")

    val n = readPositiveInt("Введите количество простых чисел n: ")
    var found = 0
    var currentNumber = 2

    while (found < n) {
        if (isPrime(currentNumber)) {
            found++
            println("$found-е число: $currentNumber")
        }
        currentNumber++
    }
}

fun isPrime(number: Int): Boolean {
    if (number < 2) return false
    if (number == 2) return true
    if (number % 2 == 0) return false

    var divisor = 3
    while (divisor * divisor <= number) {
        if (number % divisor == 0) return false
        divisor += 2
    }

    return true
}

fun task5() {
    println("Задание 5. Элементы массива, которые больше соседних")

    val numbers = intArrayOf(1, 5, 3, 8, 7, 9, 4, 10, 2)
    println("Массив: ${numbers.joinToString()}")

    val resultFor = mutableListOf<Int>()
    for (i in 1 until numbers.lastIndex) {
        if (numbers[i] > numbers[i - 1] && numbers[i] > numbers[i + 1]) {
            resultFor.add(numbers[i])
        }
    }
    println("Результат через for: ${resultFor.joinToString()}")

    val resultWhile = mutableListOf<Int>()
    var index = 1
    while (index < numbers.lastIndex) {
        if (numbers[index] > numbers[index - 1] && numbers[index] > numbers[index + 1]) {
            resultWhile.add(numbers[index])
        }
        index++
    }
    println("Результат через while: ${resultWhile.joinToString()}")

    val resultForEach = mutableListOf<Int>()
    numbers.forEachIndexed { i, value ->
        if (i != 0 && i != numbers.lastIndex && value > numbers[i - 1] && value > numbers[i + 1]) {
            resultForEach.add(value)
        }
    }
    println("Результат через forEach: ${resultForEach.joinToString()}")
}

fun task6() {
    println("Задание 6. Произведение, min и max элементов массива")

    val numbers = arrayOf(3, -2, 7, 4, -1)
    println("Массив: ${numbers.joinToString()}")

    var productFor = 1
    var minFor = numbers[0]
    var maxFor = numbers[0]

    for (number in numbers) {
        productFor *= number
        if (number < minFor) minFor = number
        if (number > maxFor) maxFor = number
    }
    println("Через for: произведение = $productFor, min = $minFor, max = $maxFor")

    var productWhile = 1
    var minWhile = numbers[0]
    var maxWhile = numbers[0]
    var index = 0

    while (index < numbers.size) {
        val number = numbers[index]
        productWhile *= number
        if (number < minWhile) minWhile = number
        if (number > maxWhile) maxWhile = number
        index++
    }
    println("Через while: произведение = $productWhile, min = $minWhile, max = $maxWhile")

    var productForEach = 1
    var minForEach = numbers[0]
    var maxForEach = numbers[0]

    numbers.forEach { number ->
        productForEach *= number
        if (number < minForEach) minForEach = number
        if (number > maxForEach) maxForEach = number
    }
    println("Через forEach: произведение = $productForEach, min = $minForEach, max = $maxForEach")

    val productReduce = numbers.reduce { accumulator, value -> accumulator * value }
    println("Через reduce(): произведение = $productReduce")

    println("Через min() и max(): min = ${numbers.min()}, max = ${numbers.max()}")
}

fun task7() {
    println("Задание 7. Решение квадратного уравнения ax^2 + bx + c = 0")

    val a = readDouble("Введите коэффициент a: ")
    val b = readDouble("Введите коэффициент b: ")
    val c = readDouble("Введите коэффициент c: ")

    quadraticRoot(a, b, c)
}

fun sqr(n: Double): Double = n * n

fun discriminant(a: Double, b: Double, c: Double): Double = sqr(b) - 4 * a * c

fun rootsNumber(a: Double, b: Double, c: Double): Int {
    if (a == 0.0) return -1

    val d = discriminant(a, b, c)

    return when {
        d > 0 -> 2
        d == 0.0 -> 1
        else -> 0
    }
}

fun quadraticRoot(a: Double, b: Double, c: Double) {
    val d = discriminant(a, b, c)
    println("Дискриминант: $d")

    when (rootsNumber(a, b, c)) {
        -1 -> println("Это не квадратное уравнение, потому что коэффициент a равен 0.")
        0 -> println("Корней нет.")
        1 -> {
            val x = -b / (2 * a)
            println("Один корень: x = $x")
        }
        2 -> {
            val x1 = (-b + sqrt(d)) / (2 * a)
            val x2 = (-b - sqrt(d)) / (2 * a)
            println("Два корня: x1 = $x1, x2 = $x2")
        }
    }
}

fun task8() {
    println("Задание 8. Класс с одномерным массивом")

    val numbers = intArrayOf(5, -3, 10, 2, -1)
    val numberArray = NumberArray(numbers)

    println("Массив: ${numbers.joinToString()}")
    println("Сумма положительных элементов: ${numberArray.sumPositiveElements()}")
    println("Произведение элементов: ${numberArray.productElements()}")
    println("Среднее арифметическое: ${numberArray.averageValue()}")
}

class NumberArray(private val numbers: IntArray) {
    fun sumPositiveElements(): Int {
        var sum = 0

        for (number in numbers) {
            if (number > 0) {
                sum += number
            }
        }

        return sum
    }

    fun productElements(): Int {
        var product = 1

        for (number in numbers) {
            product *= number
        }

        return product
    }

    fun averageValue(): Double {
        var sum = 0

        for (number in numbers) {
            sum += number
        }

        return sum.toDouble() / numbers.size
    }
}

fun task9() {
    println("Задание 9. Класс Vector")

    val vector1 = Vector(1.0, 2.0, 3.0)
    val vector2 = Vector(3.0, 2.0, 1.0)

    println("Вектор 1: $vector1")
    println("Вектор 2: $vector2")
    println("Длина вектора 1: ${vector1.length()}")
    println("Длина вектора 2: ${vector2.length()}")
    println("Скалярное произведение через метод: ${vector1.dot(vector2)}")
    println("Скалярное произведение через infix: ${vector1 scalar vector2}")
    println("Скалярное произведение через оператор *: ${vector1 * vector2}")
    println("Скалярное произведение через внешнюю функцию: ${scalarProduct(vector1, vector2)}")
}

class Vector(private val x: Double, private val y: Double, private val z: Double) {
    fun length(): Double = sqrt(x * x + y * y + z * z)

    fun dot(other: Vector): Double = x * other.x + y * other.y + z * other.z

    infix fun scalar(other: Vector): Double = dot(other)

    operator fun times(other: Vector): Double = dot(other)

    override fun toString(): String = "Vector(x=$x, y=$y, z=$z)"
}

fun scalarProduct(first: Vector, second: Vector): Double = first.dot(second)

fun task10() {
    println("Задание 10. Наследование Vehicle")

    val vehicles = listOf(
        Boat(),
        Plane(),
        Tank()
    )

    vehicles.forEach { vehicle ->
        vehicle.start()
        vehicle.stop()
        println()
    }
}

open class Vehicle(
    open var speed: Int = 0,
    open var name: String = "Транспортное средство"
) {
    open fun start() {
        println("$name начало движение со скоростью $speed км/ч")
    }

    open fun stop() {
        println("$name остановилось")
    }
}

class Boat : Vehicle(speed = 35, name = "Лодка") {
    override fun start() {
        println("$name начала движение по воде со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановилась у причала")
    }
}

class Plane : Vehicle(speed = 850, name = "Самолет") {
    override fun start() {
        println("$name начал движение по взлетной полосе со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановился после посадки")
    }
}

class Tank : Vehicle(speed = 60, name = "Танк") {
    override fun start() {
        println("$name начал движение по пересеченной местности со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановился")
    }
}

fun readInt(message: String): Int {
    while (true) {
        print(message)
        val input = readln().trim()
        val number = input.toIntOrNull()

        if (number != null) {
            return number
        }

        println("Ошибка: введите целое число.")
    }
}

fun readPositiveInt(message: String): Int {
    while (true) {
        val number = readInt(message)

        if (number > 0) {
            return number
        }

        println("Ошибка: число должно быть больше 0.")
    }
}

fun readDouble(message: String): Double {
    while (true) {
        print(message)
        val input = readln().trim().replace(',', '.')
        val number = input.toDoubleOrNull()

        if (number != null) {
            return number
        }

        println("Ошибка: введите число.")
    }
}
