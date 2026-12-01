fun main(args: Array<String>) {
    val day = args.firstOrNull()?.toIntOrNull() ?: error("Usage: ./gradlew run --args=\"<day>\"")
    val name = "Day%02d".format(day)
    val input = readInput(name)
    val solver = Class.forName(name).getField("INSTANCE").get(null)
    for (part in listOf("part1", "part2")) {
        val method = solver::class.java.getMethod(part, List::class.java)
        val start = System.nanoTime()
        val result = method.invoke(solver, input)
        println("$name $part: $result (${(System.nanoTime() - start) / 1_000_000} ms)")
    }
}
