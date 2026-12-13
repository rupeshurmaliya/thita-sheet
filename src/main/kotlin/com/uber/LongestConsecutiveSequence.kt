package com.uber


/**
 * Time complexity: 
 * 
 * 
 * Space complexity: 
 *
 * []()
 */

class LongestConsecutiveSequence {

    fun longestConsecutive(nums: IntArray): Int {
        // If the array is empty, the longest sequence is 0
        if (nums.isEmpty()) return 0

        // Put all numbers into a HashSet for O(1) lookups.
        // This also automatically removes duplicates, which we don't need to count twice.
        val set = nums.toHashSet()
        var maxStreak = 0


        // Iterate through the unique numbers in the set
        for (num in nums) {

            // OPTIMIZATION: Only start counting if 'num' is the FIRST number of a sequence.
            // If 'num - 1' is in the set, 'num' is in the middle of a sequence, so we skip it.
            if (!set.contains(num - 1)) {
                var number = num
                var currentStreak = 0
                // Keep looking for the next consecutive number
                while (set.contains(number)) {
                    currentStreak++
                    number++
                }
                // Update the longest streak found so far
                maxStreak = maxOf(currentStreak, maxStreak)
            }
        }

        return maxStreak
    }

}