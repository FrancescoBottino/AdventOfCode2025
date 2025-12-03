package adventOfCode.year2025

infix fun Int.pow(exponent: Int): Long {
    val base = this
    var result = 1L
    repeat(exponent) { result *= base }
    return result
}