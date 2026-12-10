fun main() {
    // dane ucznia
    val studentName: String = "Kuba"
    val major: String = "Technik programista"
    var studentClass: String = "2A"
    var completedModules: Int = 1

    // zmiana wartosci
    studentClass = "2B"
    completedModules += 1

    println("=== Profil ucznia ===")
    println("Imię / pseudonim: $studentName")
    println("Klasa: $studentClass")
    println("Kierunek kształcenia: $major")
    println("Ukończone moduły: $completedModules")
    println()