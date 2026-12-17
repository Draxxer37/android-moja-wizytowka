@file:JvmName("StudentGodziny")

fun main() {
    // dane ucznia
    val studentName: String = "Piotr"
    val major: String = "Technik bezrobotny informatyk"
    var studentClass: String = "4Ta"
    var completedModules: Int = 1

    // zmiana wartosci es
    studentClass = "4Ti"
    completedModules += 1

    println("=== Profil ucznia ===")
    println("Imię / pseudonim: $studentName")
    println("Klasa: $studentClass")
    println("Kierunek kształcenia: $major")
    println("Ukończone moduły: $completedModules")
    println()

    val hoursSet1 = calculateTotalHours(hoursPerWeek = 4, weeks = 12)
    val hoursSet2 = calculateTotalHours(hoursPerWeek = 6, weeks = 8)

    println("=== Łączna liczba godzin zajęć ===")
    println("Zestaw 1 (4 godz./tydz. przez 12 tyg.): $hoursSet1 godz.")
    println("Zestaw 2 (6 godz./tydz. przez 8 tyg.): $hoursSet2 godz.")
}

fun calculateTotalHours(hoursPerWeek: Int, weeks: Int): Int {
    return hoursPerWeek * weeks
}
