object Day01 {
    fun part1(input: List<String>): Int {
        val map = input.groupingBy { it.toInt() }.eachCount()

        val topThree = map.entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }

        return topThree.fold(1) { acc, n -> acc * n }
    }

    fun part2(input: List<String>): Int {
        val map = input.groupingBy { it.toInt() }.eachCount()

        val bottomThree = map.entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }

        return bottomThree.fold(1) { acc, n -> acc * n }
    }
}

fun main() {
    val input = readInput("Day01")
    Day01.part1(input).println()
    Day01.part2(input).println()
}
