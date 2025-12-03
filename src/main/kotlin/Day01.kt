package adventOfCode.year2025

import kotlin.math.abs

object Day01 {
    fun part1(inputString: String): Int {
        var current = 50
        var count = 0

        inputString
            .lines()
            .forEach { line ->
                val absValue = line.drop(1).toInt()
                val value = if(line.startsWith("L")) -absValue else absValue
                current = Math.floorMod(current + value, 100)
                if(current == 0) count++
            }

        return count
    }

    fun part2(inputString: String): Int {
        var current = 50
        var count = 0

        inputString
            .lines()
            .forEach { line ->
                val absValue = line.drop(1).toInt()
                val value = if(line.startsWith("L")) -absValue else absValue
                val newValue = current + value

                val increment = if (value > 0) {
                    newValue / 100
                } else {
                    val distToZero = if (current == 0) 100 else current

                    if (abs(value) >= distToZero) {
                        1 + (abs(value) - distToZero) / 100
                    } else {
                        0
                    }
                }

                count += increment
                current = Math.floorMod(newValue, 100)
            }

        return count
    }
}