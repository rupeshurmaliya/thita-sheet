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

    // Pick and not pick
    // Trick: Visualise how it will work in manually if you have to do it then convert the logic into code.
    fun subsequences(arr: IntArray): MutableList<List<Int>> {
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
        backtrack(0, arr)
        return result
    }

    fun subsequenceOfK(k: Int, arr: IntArray): MutableList<List<Int>> {
        val current = mutableListOf<Int>()
        val result = mutableListOf<List<Int>>()

        fun backtrack(index: Int, arr: IntArray): Boolean {
            if (index == arr.size) {
                if (current.sum() == k) {
                    result.add(current.toList())
                    return true
                }
                return false
            }

            current.add(arr[index])
            if (backtrack(index + 1, arr)) return true


            current.removeAt(current.lastIndex)
            return backtrack(index + 1, arr)
        }

        backtrack(0, arr)
        return result
    }


}

fun main() {
    val recursionProblems = RecursionProblems()
    println(recursionProblems.fibonacci(4))
    println(recursionProblems.subsequences(intArrayOf(3, 1, 2)))
    println("Total sub sequence of {1, 2, 1} of sum 2 will be: ${recursionProblems.subsequenceOfK(2, intArrayOf(1, 2, 1))}")
}