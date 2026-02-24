package alias

// экзамен 2
class ExamTypeB(
    var subjectName: String,
    var maxScore: Int,
    var duration: Int
) {
    fun getExamInfo(): String {
        return "Экзамен тип B: $subjectName, макс. балл: $maxScore, время: $duration мин"
    }

    fun checkPass(score: Int): Boolean {
        return score >= maxScore * 0.6
    }

    fun recommendTime(): String {
        return when {
            duration > 180 -> "Длинный экзамен, планируйте время"
            duration > 120 -> "Средний экзамен"
            else -> "Короткий экзамен"
        }
    }
    //typealias ExamDerived = ExamTypeB
}