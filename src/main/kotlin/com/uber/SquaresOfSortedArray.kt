package com.uber


/**
 * Time complexity: 
 * 
 * 
 * Space complexity: 
 *
 * [977. Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)
 */

class SquaresOfSortedArray {

    fun sortedSquares(nums: IntArray): IntArray {

        var left = 0
        var right = nums.lastIndex
        val result = IntArray(nums.size)
        var index = nums.lastIndex

        while (left <= right) {
            val leftSq = nums[left] * nums[left]
            val rightSq = nums[right] * nums[right]

            if (leftSq > rightSq) {
                result[index] = leftSq
                left++
            } else {
                result[index] = rightSq
                right--
            }
            index--
        }
        return result
    }
}