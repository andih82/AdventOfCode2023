package `2026`

import aoc.Day

class Day1 : Day(1, 2026) {


    fun solve1() : Int {
        return puzzle.groupBy { it }
            .mapValues { it.value.size }
            .map { Pair(it.key, it.value) }
            .sortedByDescending { it.second }
            .take(3)
            .fold(1) { acc, v ->  acc * v.first.toInt()}
    }

    fun solve2() : Int {
        return puzzle.groupBy { it }
            .mapValues { it.value.size }
            .map { Pair(it.key, it.value) }
            .sortedBy { it.second }
            .take(3)
            .fold(1) { acc, v ->  acc * v.first.toInt()}
    }
}

fun main() {
    // Does not work, only solved part 1 without cache
    val day = Day1();
    println(day.solve1())
    println(day.solve2())
}