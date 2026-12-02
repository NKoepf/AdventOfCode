package Day01

import java.io.File
import java.util.stream.Collectors.groupingBy
import kotlin.math.abs

fun main() {
    Day01.run()
}

class Day01 {
    companion object {
        fun run() {
            val input = File("2026/src/Day01/input.txt")
            val ids: Map<String, Int> = input.readLines().groupingBy { it }.eachCount()
            println(ids)


            val top3: List<Map.Entry<String, Int>> = ids.entries.sortedByDescending { it.value }.take(3)
            val flop3: List<Map.Entry<String, Int>> = ids.entries.sortedBy { it.value }.take(3)

            var product = 1
            top3.forEach { product *= Integer.parseInt(it.key) }
            println("part1: top 3 multiplied: ${product}")
            product = 1
            flop3.forEach { product *= Integer.parseInt(it.key) }
            println("part2: flop 3 multiplied: ${product}")}



    }
}