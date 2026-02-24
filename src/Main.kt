import base.Person
import derived.Entrant
import derived.Teacher
import university.Faculty


fun main() {
    // создание препод-лей
    println("--- Преподаватели ---")
    val teacher1 = Teacher("Иван Петров", 45, "Математика", 20)
    val teacher2 = Teacher("Елена Смирнова", 38, "Русский язык", 12)

    teacher1.introduce()
    println("Категория: ${teacher1.getCategory()}")
    teacher2.introduce()
    println("Категория: ${teacher2.getCategory()}")
    println()

    //  создание фак-та
    println("--- Факультеты ---")
    val mathFaculty = Faculty("Прикладная математика", 65)
    val langFaculty = Faculty("Филология", 60)

    println("Факультет: ${mathFaculty.name}, проходной балл: ${mathFaculty.passingScore}")
    println("Факультет: ${langFaculty.name}, проходной балл: ${langFaculty.passingScore}\n")

    // создание абитурентов
    println("--- Абитуриенты ---")
    val entrant1 = Entrant("Алексей Иванов", 18, "Прикладная математика")
    val entrant2 = Entrant("Мария Петрова", 19, "Прикладная математика")
    val entrant3 = Entrant("Дмитрий Сидоров", 18, "Филология")
    val entrant4 = Entrant("Анна Козлова", 18, "Филология")

    entrant1.introduce()
    entrant2.introduce()
    entrant3.introduce()
    entrant4.introduce()
    println()

    // регистрация
    println("--- Регистрация на факультеты ---")
    mathFaculty.registerEntrant(entrant1)
    mathFaculty.registerEntrant(entrant2)
    langFaculty.registerEntrant(entrant3)
    langFaculty.registerEntrant(entrant4)
    println()

    // сдача экз-ов

    println("--- Экзамены ---")

    // математический факультет
    teacher1.gradeEntrant(entrant1, 85)
    teacher1.gradeEntrant(entrant1, 90)
    teacher1.gradeEntrant(entrant2, 45)
    teacher1.gradeEntrant(entrant2, 60)

    // филологический факультет
    teacher2.gradeEntrant(entrant3, 75)
    teacher2.gradeEntrant(entrant3, 80)
    teacher2.gradeEntrant(entrant4, 90)
    teacher2.gradeEntrant(entrant4, 85)
    println()

    // 6результаты
    println("--- Результаты экзаменов ---")
    println("Алексей: средний балл ${"%.2f".format(entrant1.averageScore())} - ${if (entrant1.isPassed()) "СДАЛ" else "НЕ СДАЛ"}")
    println("Мария: средний балл ${"%.2f".format(entrant2.averageScore())} - ${if (entrant2.isPassed()) "СДАЛ" else "НЕ СДАЛ"}")
    println("Дмитрий: средний балл ${"%.2f".format(entrant3.averageScore())} - ${if (entrant3.isPassed()) "СДАЛ" else "НЕ СДАЛ"}")
    println("Анна: средний балл ${"%.2f".format(entrant4.averageScore())} - ${if (entrant4.isPassed()) "СДАЛ" else "НЕ СДАЛ"}")
    println()

    // зачисление
    println("--- Зачисленные абитуриенты ---")

    val admittedMath = mathFaculty.getAdmittedEntrants()
    println("Факультет ${mathFaculty.name}:")
    if (admittedMath.isEmpty()) {
        println("  Нет зачисленных")
    } else {
        admittedMath.forEach { println("  - ${it.name} (средний балл: ${"%.2f".format(it.averageScore())})") }
    }

    val admittedLang = langFaculty.getAdmittedEntrants()
    println("Факультет ${langFaculty.name}:")
    if (admittedLang.isEmpty()) {
        println("  Нет зачисленных")
    } else {
        admittedLang.forEach { println("  - ${it.name} (средний балл: ${"%.2f".format(it.averageScore())})") }
    }
    println()

}
