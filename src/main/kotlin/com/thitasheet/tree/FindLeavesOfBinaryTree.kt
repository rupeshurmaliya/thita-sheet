package com.thitasheet.tree


/**
 *  • Time Complexity: O(N)
 *
 *       • Every node in the binary tree is visited exactly once during the postorder traversal.
 *       • Adding to result[currentHeight] is an O(1) amortized operation.
 *       • Overall time is strictly linear in the number of nodes N.
 *
 *
 *   • Space Complexity: O(H) auxiliary stack space
 *
 *       • H is the height of the tree.
 *       • In the worst case (a completely skewed tree), H = N, so call stack space is O(N).
 *       • In the best/average case (balanced tree), H = log N, so call stack space is O(log N).
 *       • Storing the output takes O(N) space to hold all N node values.
 *
 * [366. Find Leaves of Binary Tree](https://leetcode.com/problems/find-leaves-of-binary-tree)
 *
 * [YouTube Solution](https://www.youtube.com/watch?v=VZCWLZ5PvKM)
 */

class FindLeavesOfBinaryTree {

    fun findLeaves(root: TreeNode?): List<List<Int>> {
        val result = mutableListOf<MutableList<Int>>()
        computeHeightAndCollect(root, result = result)
        return result
    }

    private fun computeHeightAndCollect(node: TreeNode?, result: MutableList<MutableList<Int>>): Int {
        // Base case: null nodes have height -1
        if (node == null) return -1

        // Bottom-up: compute left and right subtree heights
        val leftHeight = computeHeightAndCollect(node.left, result)
        val rightHeight = computeHeightAndCollect(node.right, result)

        // Current node's height is 1 + max height of its children
        val currentHeight = 1 + maxOf(leftHeight, rightHeight)

        // Expand result list if we encounter this height level for the first time
        if (result.size == currentHeight) {
            result.add(mutableListOf())
        }

        // Add node value to the bucket corresponding to its removal round
        result[currentHeight].add(node.`val`)

        return currentHeight
    }


    /**
     * ## 2. Brute Force Approach
     *
     *   The brute-force way literally follows the problem description:
     *
     *   1. Loop while root is not null.
     *   2. In each iteration, run a DFS to find all current leaf nodes, append their values to a list for this round, and disconnect them from their parents by setting the parent's left or right pointer to null.
     *   3. Add the round's list to result.
     *
     * Time Complexity: O(N^2)
     *
     * Space Complexity: O(H)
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