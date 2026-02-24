package derived

import base.Person

class Entrant : Person {
    var faculty: String = ""
    var examScores: MutableList<Int> = mutableListOf()

    constructor()

    constructor(name: String, age: Int, faculty: String) : super(name, age) {
        this.faculty = faculty
    }

    // добавить оценку за экзамен
    fun addScore(score: Int) {
        if (score in 0..5) {
            examScores.add(score)
            println("Абитуриенту $name добавлена оценка: $score")
        } else {
            println("Ошибка: оценка должна быть от 0 до 5")
        }
    }

    //  средний балл
    fun averageScore(): Double {
        if (examScores.isEmpty()) return 0.0
        return  examScores.average()
    }

    // сдал ли экзамены
    fun isPassed(): Boolean {
        return averageScore() >= 3
    }

    //  информация об абитуриенте
    fun getInfo(): String {
        return "$name (факультет: $faculty), баллы: ${examScores.joinToString()}, средний: ${"%.2f".format(averageScore())}"
    }

    override fun introduce() {
        println("Абитуриент $name, $age лет, поступает на $faculty")
    }
}