object Day02 {
    const val COLORS = "roygbv"
    fun part1(input: String): Int {
        var steps = 0

        for (char in input.toCharArray()) {
            while (char != COLORS[++steps % 6]);

        }

        return steps
    }

    // This is very hacky lmao
    fun part2(input: String): Int {
        return (input.length * 6) - 5
    }
}

fun main() {
    val input = readInputText("Day02")
    Day02.part1(input).println()
    Day02.part2(input).println()
}
