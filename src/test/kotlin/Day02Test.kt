import kotlin.test.Test
import kotlin.test.assertEquals

class Day02Test {
    private val example = "roygbv"

    @Test
    fun part1() = assertEquals(11, Day02.part1(example))

    @Test
    fun part2() = assertEquals(31, Day02.part2(example))
}
