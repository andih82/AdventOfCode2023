package `2026`

import Grid
import aoc.Day
import kotlin.math.absoluteValue
import kotlin.streams.toList

class Day3 : Day(3, 2026) {

    val forest: Grid<Int>
    val trees: List<Pair<Int, Int>>

    init {
        forest = Grid<Int>(puzzle) { line -> line.chars().map {
            if(it.toChar() ==  '#') 1 else 0 }.toList() }
        trees = forest.grid.flatMapIndexed { index, ints ->
            ints.mapIndexed { index2, i ->
                if(1 == i) Pair(index,index2) else Pair(-1,-1)
            }
        }.filter { it.first != -1 && it.second != -1 }.toList()
    }

    fun solve1() : Int {
        return trees.flatMap { tree ->
            trees.filter { tree.first == it.first }
                .map { it.second - tree.second }
                .filter { it > 0}
                .map {
                    if(trees.contains(Pair(tree.first, tree.second + it)) &&
                trees.contains(Pair(tree.first + it, tree.second))  &&
                trees.contains(Pair(tree.first + it, tree.second + it)))
                1 else 0 }.toList()
        }.sum()
    }

    fun solve2() : Int {
        val patterns = mutableSetOf<List<Pair<Int, Int>>>()
        for (i in 0..< trees.size  ){
            for(j in i + 1..< trees.size) {
                val pattern = findPattern(trees[i ], trees[j])
                if(pattern.isEmpty() || pattern.size < 4) continue
                patterns.add(pattern)
            }
        }
        val squares = patterns.filter { trees.containsAll(it) }
        return squares.size;
    }

    fun findPattern(a : Pair<Int, Int>, b : Pair<Int, Int>) : List<Pair<Int, Int>> {
        val diff = Pair((b.first - a.first).absoluteValue, (b.second - a.second).absoluteValue)
        val pattern = mutableSetOf<Pair<Int, Int>>()
        pattern.add(a)
        pattern.add(a.first + diff.second to a.second + diff.first)
        val d = Pair(a.first + diff.first, a.second - diff.second)
        val c = Pair(d.first + diff.second, d.second + diff.first)
        pattern.add(c)
        pattern.add(d)
        if(pattern.find { it.first < 0 || it.second < 0 } != null){
            return emptyList()
        }
        return pattern.sortedWith(compareBy({ it.first }, { it.second }))
    }

    fun printPattern(pattern: List<Pair<Int, Int>>) {
        for(i in 0..forest.grid.first().size - 1){
            for(j in 0..forest.grid.size - 1) {
                if (pattern.contains(Pair(i, j))) print("#") else print(".")
            }
            println()
        }
    }
}

fun main() {
    val day = Day3()
    println(day.solve1())
    println(day.solve2())
}