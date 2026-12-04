import kotlin.test.Test
import kotlin.test.assertEquals

class Day03Test {
    private val example = """
    #...#
    .....
    ..#.#
    .....
    #.#.#
    """.trimIndent().lines()

    private val fullExample = """
    #####
    #####
    #####
    #####
    #####
    """.trimIndent().lines()

    private val fullExampleLarge = """
    #######
    #######
    #######
    #######
    #######
    #######
    #######
    """.trimIndent().lines()

    private val exampleFive = """
    #.#.#
    .....
    #.#.#
    .....
    #.#.#
    """.trimIndent().lines()

    private val rotatedSixExample = """
    ..#....
    ....#..
    .#....#
    ...#...
    #....#.
    ..#....
    ....#..
    """.trimIndent().lines()

    private val simple = """
    #.#.#
    .....
    #.#..
    .....
    #...#
    """.trimIndent().lines()

    @Test
    fun part1() = assertEquals(2, Day03.part1(example))

    @Test
    fun part1__fullField() = assertEquals(30, Day03.part1(fullExample))

    @Test
    fun part1__fiveSquares() = assertEquals(5, Day03.part1(exampleFive))

    @Test
    fun part2() = assertEquals(6, Day03.part2(rotatedSixExample))

    @Test
    fun part2__simple() = assertEquals(2, Day03.part2(simple))

    @Test
    fun part2__fullField() = assertEquals(196, Day03.part2(fullExampleLarge))
}
