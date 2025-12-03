package adventOfCode.year2025

object Day03 {
    fun part1(inputString: String): Long = solve(inputString, 2)

    fun part2(inputString: String): Long = solve(inputString, 12)

    private fun solve(inputString: String, amount: Int): Long {
        return inputString
            .lines()
            .map { line -> IntArray(line.length) { i -> line[i] - '0' } }
            .sumOf { batteryBank -> findBestJoltage(batteryBank, amount) }
    }

    private tailrec fun findBestJoltage(batteryBank: IntArray, amount: Int, offset: Int = 0, cumulativeResult: Long = 0): Long {
        if (batteryBank.size - offset == amount) {
            var finalResult = cumulativeResult
            for (i in offset until batteryBank.size) {
                finalResult = (finalResult * 10) + batteryBank[i]
            }
            return finalResult
        }

        var max = batteryBank[offset]
        var index = offset

        if(max < 9) {
            for(i in (offset + 1) .. (batteryBank.size - amount)) {
                val current = batteryBank[i]

                if(current == 9) {
                    max = 9
                    index = i
                    break
                }

                if(current > max) {
                    max = current
                    index = i
                }
            }
        }

        val newResult = cumulativeResult * 10L + max
        if(amount == 1) return newResult

        return findBestJoltage(batteryBank, amount - 1, index + 1, newResult)
    }
}