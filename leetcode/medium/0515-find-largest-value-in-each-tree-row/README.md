# Find Largest Value in Each Tree Row

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `root` of a binary tree, return *an array of the largest value in each row* of the tree **(0-indexed)**.

 

 **Example 1:** 

```
Input: root = [1,3,2,5,3,null,9]
Output: [1,3,9]

```

 **Example 2:** 

```
Input: root = [1,2,3]
Output: [1,3]

```

 

 **Constraints:** 

- The number of nodes in the tree will be in the range `[0, 104]`.
- `-231 <= Node.val <= 231 - 1`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 20.08%)  
**Memory:** 46.8 MB (beats 56.35%)  
**Submitted:** 2026-12-15T12:03:15.222Z  

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public static void bfs(TreeNode root, List<Integer> res) {
        if (root == null)
            return;
        int max = Integer.MIN_VALUE;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null);
        while (!queue.isEmpty()) {
            TreeNode curr = queue.remove();
            if (curr != null)
                max = Math.max(max, curr.val);
            if (curr == null) {
                res.add(max);
                max = Integer.MIN_VALUE;
                if (queue.isEmpty()) {
                    break;
                } else
                    queue.add(null);
            } else {
                if (curr.left != null) {
                    queue.add(curr.left);
                }
                if (curr.right != null) {
                    queue.add(curr.right);
                }
            }
        }
    }

    public List<Integer> largestValues(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        bfs(root, res);
        return res;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-largest-value-in-each-tree-row/)