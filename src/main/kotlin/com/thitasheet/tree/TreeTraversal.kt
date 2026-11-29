package com.thitasheet.tree

import java.util.*

class TreeTraversal {

    fun preOrderTraversal(treeNode: TreeNode?) {
        val stack = Stack<TreeNode>()
        stack.add(treeNode!!)
        /*
         * Push the root and do the same process as recursive one but in this way : a)
         * Print the node's data b) Push its right child c) Push its left child. This is
         * done because stack if LIFO so left child is operated first.
         */
        while (stack.isEmpty().not()) {
            val tree = stack.pop()
            print("${tree.`val`} ")
            tree.right?.let { stack.add(it) }
            tree.left?.let { stack.add(it) }
        }
    }

    fun preOrderTraversalRefactored(root: TreeNode?) {
        // 1. Safety first: Handle empty tree gracefully
        if (root == null) return

        // 2. Use ArrayDeque as our Stack
        val stack = ArrayDeque<TreeNode>()
        stack.addLast(root) // Using standard ArrayDeque push equivalent

        // 3. Idiomatic isNotEmpty()
        while (stack.isNotEmpty()) {
            val curr = stack.removeLast() // Using standard ArrayDeque pop equivalent

            // 4. Visit the node (Pre-order: Node -> Left -> Right)
            print("${curr.`val`} ")

            // 5. Push Right first (so it gets processed AFTER Left due to LIFO)
            curr.right?.let { stack.addLast(it) }

            // 6. Push Left second
            curr.left?.let { stack.addLast(it) }
        }
    }


    fun inOrderTraversalRefactored(root: TreeNode?) {
        // 1. Use ArrayDeque (Modern, non-synchronized)
        val stack = ArrayDeque<TreeNode>()
        var curr = root

        // 2. Unified loop: Handles initial dive and right-subtree dive
        while (curr != null || stack.isNotEmpty()) {

            // 3. Keep diving left whenever possible (The "Dive")
            while (curr != null) {
                stack.addLast(curr) // Using standard ArrayDeque push equivalent
                curr = curr.left
            }

            // 4. Visit the node (The "Process")
            curr = stack.removeLast() // Using standard ArrayDeque pop equivalent
            print("${curr.`val`} ")

            // 5. Shift to the right child (The "Transition")
            // If curr.right is null, the next iteration will just pop from stack.
            curr = curr.right
        }
    }

    /**
     * Performs an iterative in-order traversal of a binary tree.
     * Time Complexity: O(n) - visits each node exactly once.
     * Space Complexity: O(h) - where h is the height of the tree.
     */
    fun inorderTraversal(root: TreeNode?): List<Int> {
        val result = mutableListOf<Int>()
        val stack = ArrayDeque<TreeNode>()
        var current = root

        // We continue as long as there are nodes to visit or nodes on the stack
        while (current != null || stack.isNotEmpty()) {
            // 1. Reach the leftmost node of the current subtree
            while (current != null) {
                stack.addLast(current) // Using standard ArrayDeque push equivalent
                current = current.left
            }

            // 2. Current is null at this point, so we pop from stack
            val node = stack.removeLast() // Using standard ArrayDeque pop equivalent

            // 3. Visit the node (add to result)
            result.add(node.`val`)

            // 4. We have visited the left and the root, now go right
            current = node.right
        }

        return result
    }

    fun postOrderTraversal(treeNode: TreeNode?) {
        var current = treeNode
        val stack: Deque<TreeNode> = LinkedList()
        while (current != null || stack.isEmpty().not()) {
            if (current != null) {
                stack.addFirst(current)
                current = current.left
            } else {
                var temp: TreeNode? = stack.peek().right
                if (temp == null) {
                    temp = stack.poll()
                    print("${temp.`val`} ")
                    while (stack.isEmpty().not() && temp == stack.peek().right) {
                        temp = stack.poll()
                        print("${temp.`val`} ")
                    }
                } else {
                    current = temp
                }
            }
        }
    }

    fun postOrderTraversalRefactored(root: TreeNode?) {
        val stack = ArrayDeque<TreeNode>()
        var curr = root
        var lastVisited: TreeNode? = null

        while (curr != null || stack.isNotEmpty()) {
            if (curr != null) {
                // 1. Dive Left
                stack.addLast(curr) // Using standard ArrayDeque push equivalent
                curr = curr.left
            } else {
                val peekNode = stack.last() // Using standard ArrayDeque peek equivalent

                // 2. If right child exists and we haven't come back from it yet...
                if (peekNode.right != null && lastVisited != peekNode.right) {
                    // ...move to the right child
                    curr = peekNode.right
                } else {
                    // 3. Otherwise, we are done with subtrees. Visit the Node.
                    print("${peekNode.`val`} ")
                    lastVisited = stack.removeLast() // Using standard ArrayDeque pop equivalent
                }
            }
        }
    }
}