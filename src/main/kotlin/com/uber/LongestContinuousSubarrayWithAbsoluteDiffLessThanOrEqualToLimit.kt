package com.uber

import java.lang.Math.max
import java.lang.Math.min
import kotlin.math.abs


/**
 * Time complexity: 
 * 
 * 
 * Space complexity: 
 *
 * []()
 */

class LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLimit {

    fun longestSubarray(nums: IntArray, limit: Int): Int {
        val maxDeque = ArrayDeque<Int>() // Stores indices of elements in decreasing order
        val minDeque = ArrayDeque<Int>() // Stores indices of elements in increasing order
        var left = 0
        var maxLength = 0

        for (right in nums.indices) {
            val num = nums[right]

            // Maintain decreasing order in maxDeque
            while (maxDeque.isNotEmpty() && nums[maxDeque.last()] <= num) {
                maxDeque.removeLast()
            }
            maxDeque.addLast(right)

            // Maintain increasing order in minDeque
            while (minDeque.isNotEmpty() && nums[minDeque.last()] >= num) {
                minDeque.removeLast()
            }
            minDeque.addLast(right)

            // If the absolute difference between max and min exceeds limit, shrink window
            while (nums[maxDeque.first()] - nums[minDeque.first()] > limit) {
                left++
                // Remove elements that are no longer within the sliding window
                if (maxDeque.first() < left) {
                    maxDeque.removeFirst()
                }
                if (minDeque.first() < left) {
                    minDeque.removeFirst()
                }
            }

            // Track maximum valid subarray length found so far
            maxLength = maxOf(maxLength, right - left + 1)
        }

        return maxLength
    }

    fun longestSubarrayBruteForce(nums: IntArray, limit: Int): Int {
        var maxLength = Int.MIN_VALUE

        for (left in 0..nums.lastIndex) {
            var minVal = nums[left]
            var maxVal = nums[left]

            for (right in left..nums.lastIndex) {
                maxVal = max(maxVal, nums[right])
                minVal = min(minVal, nums[right])

                val diff = abs(nums[left] - nums[right])

                if (diff <= limit) {
                    maxLength = maxOf((right - left + 1), maxLength)
                } else {
                    break
                }
            }
        }
        return maxLength
    }
}

fun main() {
    val arr1 = intArrayOf(8, 2, 4, 7)
    val longestContinuousSubarrays = LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLimit()
    val result = longestContinuousSubarrays.longestSubarrayBruteForce(arr1, 4)
    println("Max Length of ${arr1.contentToString()} is $result")
    val arr2 = intArrayOf(10, 1, 2, 4, 7, 2)
    val maxLen = longestContinuousSubarrays.longestSubarrayBruteForce(arr2, 5)
    println("Max length of ${arr2.contentToString()} is $maxLen")
    val arr3 = intArrayOf(1, 5, 6, 7, 8, 10, 6, 5, 6)
    val maxLength = longestContinuousSubarrays.longestSubarrayBruteForce(arr3, 4)
    println("Max length of ${arr2.contentToString()} is $maxLength")
}