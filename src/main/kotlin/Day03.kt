object Day03 {
    data class Point(val x: Int, val y: Int)

    fun findCorners(a: Point, b: Point): Pair<Point, Point> {
        val dx = b.x - a.x
        val dy = b.y - a.y

        return Pair(
            Point(b.x - dy, b.y + dx),
            Point(a.x - dy, a.y + dx)
        )
    }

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

    // Find all the trees to the right of the current tree and use their coordinates to find the other 2 using math
    fun part2(input: List<String>): Int {
        var squares = 0
        val n = input.size

        for ((lineIdx, line) in input.withIndex()) {
            val lineLength = line.length

            for ((idx, c) in line.withIndex()) {
                if (c != '#') {
                    continue
                }

                for (searchLineIdx in lineIdx until n) {
                    val currentLine = input[searchLineIdx]
                    for (searchIdx in idx + 1 until lineLength) {
                        val current = currentLine[searchIdx]

                        if (current != '#') {
                            continue
                        }

                        val (c, d) = findCorners(Point(idx, lineIdx), Point(searchIdx, searchLineIdx))

                        if (c.y !in input.indices || c.x !in line.indices || d.y !in input.indices || d.x !in line.indices) {
                            continue
                        }

                        if (input[c.y][c.x] == '#' && input[d.y][d.x] == '#') {
                            squares++
                        }
                    }

                }
            }
        }

        return squares
    }
}

fun main() {
    val input = readInput("Day03")
    Day03.part1(input).println()
    Day03.part2(input).println()
}
