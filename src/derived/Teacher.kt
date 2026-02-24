package derived
import base.Person

class Teacher : Person {
    var subject: String = ""
    var experience: Int = 0

    constructor()
    constructor(name: String, age: Int, subject: String, experience: Int) : super(name, age) {
        this.subject = subject
        this.experience = experience
    }

    // выставить оценку
    fun gradeEntrant(entrant: Entrant, score: Int) {
        println("Преподаватель $name выставляет оценку $score абитуриенту ${entrant.name}")
        entrant.addScore(score)
    }

    // получить категорию преподавателя
    fun getCategory(): String {
        return when {
            experience > 20 -> "Профессор"
            experience > 5 -> "Старший преподаватель"
            else -> "Преподаватель"
        }
    }

    // может ли преподавать предмет
    fun canTeach(subj: String): Boolean {
        return subject.lowercase() == subj.lowercase()
    }

    override fun introduce() {
        println("Преподаватель $name, предмет: $subject, опыт: $experience лет")
    }
}