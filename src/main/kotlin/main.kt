fun main() {
    val likes = 41

    val word = if (likes % 10 == 1 && likes % 100 != 11) "человеку" else "людям"

    println(message = "Понравилось $likes $word")
}