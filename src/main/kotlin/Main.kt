fun main(args: Array<String>) {
    val day = args.firstOrNull()?.toIntOrNull() ?: error("Usage: ./gradlew run --args=\"<day>\"")
    val name = "Day%02d".format(day)
    val solver = Class.forName(name).getField("INSTANCE").get(null)
    for (part in listOf("part1", "part2")) {
        val method = solver::class.java.methods.first { it.name == part && it.parameterCount == 1 }
        val input: Any = when (method.parameterTypes[0]) {
            String::class.java -> readInputText(name)
            else -> readInput(name)
        }
        val start = System.nanoTime()
        val result = method.invoke(solver, input)
        println("$name $part: $result (${(System.nanoTime() - start) / 1_000_000} ms)")
    }
}
