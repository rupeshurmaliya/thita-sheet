package com.thitasheet.recursion


/**
 * Time complexity: 
 * 
 * 
 * Space complexity: 
 *
 * []()
 */

class AdvanceRecursion {

    // Sum of the first n numbers
    fun sumOfFirstNNumbers(n: Int): Int {
        if (n < 1) return n
        return n + sumOfFirstNNumbers(n - 1)
    }

    // Sum of the first n numbers by parameterised recursion function
    tailrec fun sumOfFirstNNumbersParameterised(n: Int, sum: Int): Int {
        if (n < 1) {
            return sum
        }
        return sumOfFirstNNumbersParameterised(n - 1, sum + n)
    }

    // Factorial of N
    fun factorialOfN(n: Int): Int {
        if (n == 1) return n
        return n * factorialOfN(n - 1)
    }

    //Reverse the array by using recursion
    tailrec fun reverseArray(start: Int, end: Int, arr: IntArray): IntArray {
        if (start >= end) return arr
        else {
            val temp = arr[start]
            arr[start] = arr[end]
            arr[end] = temp
        }
        return reverseArray(start + 1, end - 1, arr)
    }

    fun reverseArrayOnePointer(start: Int, arr: IntArray): IntArray {
        if (start >= arr.lastIndex - start) return arr
        else {
            val end = arr.lastIndex - start
            val temp = arr[start]
            arr[start] = arr[end]
            arr[end] = temp
        }
        return reverseArrayOnePointer(start + 1, arr)
    }

    fun isPalindrome(str: String): Boolean {
        var start = 0
        var end = str.length - 1

        while (start < end) {
            if (str[start] != str[end]) {
                return false
            }
            start++
            end--
        }
        return true
    }

    fun isPalindrome(start: Int, end: Int, str: String): Boolean {

        // Check if start index has already reached to mid then string is palindrome
        if (start >= str.length / 2) return true

        // Check if start index is not equal to end index of string then it is not palindrome
        if (str[start] != str[end]) return false

        // Move the pointers
        return isPalindrome(start + 1, end - 1, str)

    }

}


fun main() {
    val advanceRecursion = AdvanceRecursion()
    println("Sum of first n numbers: ${advanceRecursion.sumOfFirstNNumbers(9)}")
    println("Sum of the first n numbers: ${advanceRecursion.sumOfFirstNNumbersParameterised(9, 0)}")
    println("Factorial of N: ${advanceRecursion.factorialOfN(5)}")

    val arr = intArrayOf(1, 3, 5, 7, 9, 2, 4)
    println("Original array: ${arr.contentToString()}")

    val result = advanceRecursion.reverseArray(0, arr.lastIndex, arr)
    println("Reverse of the above array: ${result.contentToString()}")

    val resultOnePointer = advanceRecursion.reverseArrayOnePointer(0, arr)
    println("Reverse of the reversed array: ${resultOnePointer.contentToString()}")

    println("Iterative: ${advanceRecursion.isPalindrome("madam")}")
    println("Recursive: ${advanceRecursion.isPalindrome(0, "madam".lastIndex, "madam")}")
}