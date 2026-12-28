package com.thitasheet.recursion


/**
 * Time complexity: 
 * 
 * 
 * Space complexity: 
 *
 * []()
 */

class RecursionProblems {

    fun fibonacci(n: Int): Int {
        if (n == 0) return 0
        if (n == 1) return 1
        return fibonacci(n - 1) + fibonacci(n - 2)
    }

    fun fib(n: Int): Int {
        if (n <= 1) return n
        var prevPrev = 0
        var prev = 1

        for (i in 2..n) {
            val current = prev + prevPrev
            prevPrev = prev
            prev = current
        }

        return prev
    }

    fun subsequences(index: Int, arr: IntArray): MutableList<List<Int>> {
        val current = mutableListOf<Int>()
        val result = mutableListOf<List<Int>>()

        fun backtrack(index: Int, arr: IntArray) {
            if (index == arr.size) {
                result.add(current.toList())
                return
            }

            current.add(arr[index])
            backtrack(index + 1, arr)

            current.removeAt(current.lastIndex)
            backtrack(index + 1, arr)
        }
        backtrack(index, arr)
        return result
    }
}

fun main() {
    val recursionProblems = RecursionProblems()
    println(recursionProblems.fibonacci(4))
    println(recursionProblems.subsequences(0, intArrayOf(3, 1, 2)))
}