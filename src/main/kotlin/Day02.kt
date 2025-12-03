package adventOfCode.year2025

object Day02 {
    fun part1(inputString: String): Long = solve(inputString) { totalLen, patternLen ->
        totalLen / patternLen == 2
    }

    fun part2(inputString: String): Long = solve(inputString) { totalLen, patternLen ->
        totalLen / patternLen >= 2
    }

    private fun solve(
        inputString: String,
        isValidPattern: (totalLength: Int, patternLength: Int) -> Boolean
    ): Long {
        return inputString
            .split(",")
            .map { it.split("-", limit = 2) }
            .sumOf { (start, end) -> sumValidIdsInRange(start, end, isValidPattern) }
    }

    private fun sumValidIdsInRange(
        startStr: String,
        endStr: String,
        isValidPattern: (Int, Int) -> Boolean
    ): Long {
        val start = startStr.toLong()
        val end = endStr.toLong()

        val range = start..end

        val startLen = startStr.length
        val endLen = endStr.length

        return (startLen .. endLen)
            .asSequence()
            .flatMap { totalLength ->
                (1..(totalLength / 2))
                    .asSequence()
                    .filter { patternLength -> totalLength % patternLength == 0 && isValidPattern(totalLength, patternLength) }
                    .flatMap { patternLength ->
                        val minPatternVal = if (totalLength == startLen) startStr.take(patternLength).toLong() else 10 pow (patternLength - 1)
                        val maxPatternVal = if (totalLength == endLen) endStr.take(patternLength).toLong() else (10 pow patternLength) - 1

                        (minPatternVal..maxPatternVal)
                            .asSequence()
                            .map { pattern -> pattern.toString().repeat(totalLength / patternLength).toLong() }
                            .filter { candidate -> candidate in range }
                    }
            }
            .toSet()
            .sum()
    }
}