package com.uber


/**
 * Time Complexity: O(M + N) where M = s.length and N = t.length.
 * * Building targetFreq takes O(N).
 * * In s, right increments M times, and left increments at most M times. Each character is added and removed from the window at most once.
 * Total iterations are bounded by O(M).
 *
 * Space Complexity: O(1)
 * * Uses two fixed-size integer arrays of size 128 (targetFreq and windowFreq), taking O(1) auxiliary memory.
 *
 * [76: Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/)
 *
 * [YouTube Solution](https://www.youtube.com/watch?v=SdeaOYoPhIs)
 */

class MinimumWindowSubstring {

    fun minWindow(s: String, t: String): String {

        if (s.isEmpty() || t.isEmpty() || s.length < t.length) return ""

        // Frequency table for target string t (ASCII range 128)
        val targetFreq = IntArray(128)
        for (char in t) {
            targetFreq[char.code]++
        }

        // Total unique characters in t that need matching
        var required = 0
        for (code in targetFreq) {
            if (code > 0) required++
        }

        val windowFreq = IntArray(128)
        var formed = 0
        var left = 0
        var minLength = Int.MAX_VALUE
        var minStart = 0

        for (right in s.indices) {
            val rightCode = s[right].code
            windowFreq[right]++

            // Increment formed if current character's target frequency is fully satisfied
            if (targetFreq[rightCode] > 0 && targetFreq[rightCode] == windowFreq[rightCode]) {
                formed++
            }

            // Shrink window from left as long as all characters requirement are satisfied
            while (formed == required) {
                val currentLength = right - left + 1

                if (currentLength < minLength) {
                    minLength = currentLength
                    minStart = left
                }

                // Remove the left character from the window to check if all the characters are requirement still satisfied
                val leftChar = s[left].code
                windowFreq[leftChar]--

                // check the condition after removing the character.
                if (targetFreq[leftChar] > 0 && windowFreq[leftChar] < targetFreq[leftChar]) formed--

                left++
            }
        }

        return if (minLength == Int.MIN_VALUE) "" else s.substring(minStart, minStart + minLength)

    }
}

fun main() {
    MinimumWindowSubstring().minWindow("AA", "AA")
}