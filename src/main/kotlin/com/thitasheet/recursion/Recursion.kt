package com.thitasheet.recursion


/**
 * [YouTube Series for learning Recursion](https://youtube.com/playlist?list=PLgUwDviBIf0rGlzIn_7rsaR2FQ5e6ZOL9&si=VtPp1foykhV6jfBR)
 */

class Recursion {

    tailrec fun printRupesh(n: Int) {
        if (n <= 0) return
        println("Rupesh")
        printRupesh(n - 1)
    }

    tailrec fun printLinearly(i: Int, n: Int) {
        if (n < i) return
        println(i)
        printLinearly(i + 1, n)
    }

    // Print in terms of n -> 1
    tailrec fun printReverse(n: Int) {
        if (n <= 0) return
        println(n)
        printReverse(n - 1)
    }

    // Print 1...N without using N+1. Print 1,2,3...N
    fun printLinearlyWithoutPlus(i: Int, n: Int) {
        if (i < 1) {
            return
        }
        printLinearlyWithoutPlus(i - 1, n)
        print(i)
    }

    // Print N...1 without using N+1. Print N...3,2,1
    fun printNTo1ByBacktrack(n: Int) {
        fun visit(i: Int) {
            if (i < 1) return
            visit(i - 1)
            print("${n - i + 1} ")
        }

        visit(n)
    }
}

fun main() {
    val recursion = Recursion()
    recursion.printRupesh(3)
    recursion.printLinearly(1, 4)
    recursion.printReverse(4)
    recursion.printLinearlyWithoutPlus(4, 4)
    println()
    print("printNTo1ByBacktrack - ")
    recursion.printNTo1ByBacktrack(3) // 3, 2, 1
}
