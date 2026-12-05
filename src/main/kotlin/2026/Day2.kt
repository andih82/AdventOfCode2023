package `2026`

import aoc.Day

class Day2 : Day(2, 2026) {

    enum class WAYPOINTS{
        r, o, y, g,b,v;

        companion object{
            fun valueOf(c: Char) = WAYPOINTS.entries.first { it.name == c.toString() }

            fun sortValues(value: Char) = when(value){
                'r' -> 6
                'o' -> 1
                'y' -> 2
                'g' -> 3
                'b' -> 4
                'v' -> 5
                else -> throw IllegalArgumentException("Invalid value: $value")
            }}


    }

    fun solve1() : Int {
        val chars =  arrayOf('r') + puzzle.first().toCharArray().toList()
        return calcSteps(chars)
    }

    fun solve2() : Int {
        val chars = arrayOf('r')+ puzzle.first().toCharArray().sortedByDescending {  WAYPOINTS.sortValues(it) }
        return calcSteps(chars)
    }

    fun calcSteps(chars: Array<Char>) : Int {
        return chars.foldIndexed(0, { i, acc, c ->
            if(i == 0) return@foldIndexed acc
            val last = chars[i-1];
            when(WAYPOINTS.valueOf(c).ordinal.compareTo(WAYPOINTS.valueOf(last).ordinal)){
                1 -> acc + WAYPOINTS.valueOf(c).ordinal - WAYPOINTS.valueOf(last).ordinal
                -1 -> acc + 6 - (WAYPOINTS.valueOf(last).ordinal - WAYPOINTS.valueOf(c).ordinal)
                else -> acc + 6
            }

        })
    }

}

fun main() {
    val day = Day2()
    println(day.solve1())
    println(day.solve2())
}