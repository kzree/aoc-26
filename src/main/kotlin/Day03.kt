object Day03 {
    fun part1(input: List<String>): Int {
        var squares = 0
        val n = input.size

        for ((lineIdx, line) in input.withIndex()) {
            val lineLength = line.length

            for ((idx, c) in line.withIndex()) {
                if (c != '#') {
                    continue
                }

                for (searchIdx in idx + 1 until lineLength) {
                    val current = line[searchIdx]

                    if (current != '#') {
                        continue
                    }

                    val lookup = lineIdx + (searchIdx - idx)

                    if (lookup >= n) {
                        break
                    }

                    if (input[lookup][idx] == '#' && input[lookup][searchIdx] == '#') {
                        squares++
                    }
                }
            }
        }

        return squares
    }

    fun part2(input: List<String>): Int {
        return 0
    }
}

fun main() {
    val input = readInput("Day03")
    Day03.part1(input).println()
    Day03.part2(input).println()
}
