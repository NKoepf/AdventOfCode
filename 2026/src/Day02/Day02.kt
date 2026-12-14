package Day02

import java.io.File
import kotlin.math.abs

fun main() {
    Day02.run()
}

class Day02 {
    companion object {
            val color: CharArray = charArrayOf('r', 'o', 'y', 'g', 'b', 'v')
        fun run() {
            val input = File("2026/src/Day02/input.txt")
            val program: CharArray = input.readLines().first().toCharArray()
            val field: CharArray = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv".toCharArray()

            // Part 1
//            runFieldCheck(field, program)

            println("PART 2:")

            // Part 2
//            runFieldCheck(field, arrangeProgram(program).toCharArray())
            println(6*program.size-5)
        }


        fun runFieldCheck(field: CharArray, program: CharArray) {
            var programIndex = 0
            var fieldIndex = field.indexOf('r')
            var steps = 0
            var totalSteps = 0

            while(true) {
                fieldIndex++

                if(fieldIndex == field.size) {fieldIndex = 0}
                steps++
                val c = field[fieldIndex]

                if(c == program[programIndex]) {
                    totalSteps += steps
                    println("steps: $steps")
                    programIndex++
                    steps = 0

                    if(programIndex == program.size) {
                        println("total steps: $totalSteps")
                        break
                    }
                }
            }
        }

        fun arrangeProgram(program: CharArray): MutableList<Char> {
            val oldProgram = program.toMutableList()
            val newProgram = mutableListOf<Char>()
            var currentChar = 'r'

            while(oldProgram.isNotEmpty()) {
                // take the current char
                newProgram.add(oldProgram.removeAt(oldProgram.indexOf(currentChar)))

                if(oldProgram.contains(currentChar)) {
                    // If there is still the current char in the old program, we continue with the same char
//                    newProgram.add(currentChar)
                    continue
                }else{
                    // If there is no more of the current char in the old program, we need to find the most valuable next char
                    var index = color.indexOf(currentChar)
                    var upperBound = 5
                    var lowerBound = 0

                    for (c in color.reversed()) {
                        if (oldProgram.contains(c)) {
                            println("Found upper bound: $c")
                            upperBound = color.indexOf(c)
                            break
                        }
                    }
                    for (c in color) {
                        if (oldProgram.contains(c)) {
                            println("Found lower bound: $c")
                            lowerBound = color.indexOf(c)
                            break
                        }
                    }

                    if(abs(index - upperBound) > abs(index - lowerBound)) {
//                        newProgram.add(color[upperBound])
                        currentChar = color[upperBound]
                    }else{
//                        newProgram.add(color[lowerBound])
                        currentChar = color[lowerBound]
                    }
                }
            }
            println(newProgram)
            return newProgram
        }

        fun getDistances(c: Char){
            val currIndex = color.indexOf(c)
            val distances = mutableMapOf<Char, Int>()
            for(i in color.indices) {
                val distance = (i - currIndex + color.size) % color.size

                if(distance == 0) {
                    distances[color[i]] = 6
                } else {
                    distances[color[i]] = distance
                }
            }
            println("Distances from $c: $distances")


        }
    }

}

