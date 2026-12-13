package com.uber


/**
 * Time complexity: 
 * 
 * 
 * Space complexity: 
 *
 * []()
 */

class TwoSum {

    fun twoSum(nums: IntArray, target: Int): IntArray {
        // Maps each seen number to its index: value -> index
        val seenIndices = mutableMapOf<Int, Int>()

        for (i in nums.indices) {
            val reminder = target - nums[i]

            // Check if the required partner was already seen earlier
            if (seenIndices.containsKey(reminder)) {
                return intArrayOf(seenIndices[reminder]!!, i)
            }
            // Store the current number and its index for future lookups
            seenIndices[i] = nums[i]
        }

        // Unreachable under valid LeetCode constraints, good defensive practice
        throw IllegalArgumentException("No two numbers add up to target: $target")
    }

}