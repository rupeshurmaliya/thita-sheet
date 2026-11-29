package com.thitasheet.tree


/**
 * Time complexity: 
 * 
 * 
 * Space complexity: 
 *
 * [366. Find Leaves of Binary Tree](https://leetcode.com/problems/find-leaves-of-binary-tree)
 *
 * [YouTube Solution](https://www.youtube.com/watch?v=VZCWLZ5PvKM)
 */

class FindLeavesOfBinaryTree {

    fun findLeaves(root: TreeNode?): List<List<Int>> {

    }


    /**
     * ## 2. Brute Force Approach
     *
     *   The brute-force way literally follows the problem description:
     *
     *   1. Loop while root is not null.
     *   2. In each iteration, run a DFS to find all current leaf nodes, append their values to a list for this round, and disconnect them from their parents by setting the parent's left or right pointer to null.
     *   3. Add the round's list to result.
     */
    fun findLeavesBruteForce(root: TreeNode?): List<List<Int>> {
        val result = mutableListOf<List<Int>>()
        var current = root

        // Repeat until the root itself is pruned
        while (current != null) {
            val currentLeaves = mutableListOf<Int>()
            current = pruneLeaves(current, currentLeaves)
            result.add(currentLeaves)
        }
        return result

    }

    // Returns null if the node itself is a leaf (pruning it)
    private fun pruneLeaves(node: TreeNode?, currentLeaves: MutableList<Int>): TreeNode? {
        if (node == null) {
            return null
        }

        // If it's a leaf node, collect it and prune it
        if (node.left == null && node.right == null) {
            currentLeaves.add(node.`val`)
            return null
        }

        node.left = pruneLeaves(node.left, currentLeaves)
        node.right = pruneLeaves(node.right, currentLeaves)

        return node
    }
}