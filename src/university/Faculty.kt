package university

import derived.Entrant
class Faculty {
    var name: String = ""
    var entrants: MutableList<Entrant> = mutableListOf()
    var passingScore: Int = 3

    constructor()
    constructor(name: String, passingScore: Int) {
        this.name = name
        this.passingScore = passingScore
    }

    // зарегистрировать абитуриента
    fun registerEntrant(entrant: Entrant) {
        if (entrant.faculty == name) {
            entrants.add(entrant)
            println("Абитуриент ${entrant.name} зарегистрирован на факультет $name")
        } else {
            println("Ошибка: абитуриент поступает на другой факультет")
        }
    }

    //  список зачисленных
    fun getAdmittedEntrants(): List<Entrant> {
        return entrants.filter { it.averageScore() >= passingScore }
    }

    //  все абитуриенты факультета
    fun showAllEntrants() {
        println("\nФакультет $name:")
        if (entrants.isEmpty()) {
            println("  Нет зарегистрированных абитуриентов")
        } else {
            entrants.forEachIndexed { index, e ->
                println("  ${index + 1}. ${e.getInfo()}")
            }
        }
    }
}