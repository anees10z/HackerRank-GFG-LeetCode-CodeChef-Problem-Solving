# Binary Tree Level Order Traversal II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `root` of a binary tree, return *the bottom-up level order traversal of its nodes' values*. (i.e., from left to right, level by level from leaf to root).

 

 **Example 1:** 

```
Input: root = [3,9,20,null,null,15,7]
Output: [[15,7],[9,20],[3]]

```

 **Example 2:** 

```
Input: root = [1]
Output: [[1]]

```

 **Example 3:** 

```
Input: root = []
Output: []

```

 

 **Constraints:** 

- The number of nodes in the tree is in the range `[0, 2000]`.
- `-1000 <= Node.val <= 1000`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.59%)  
**Memory:** 44.2 MB (beats 17.57%)  
**Submitted:** 2026-12-21T18:32:13.781Z  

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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null)
            return res;
        Queue<TreeNode> queue = new LinkedList<>();
        List<Integer> level = new ArrayList<>();
        queue.add(root);
        queue.add(null);
        while (!queue.isEmpty()) {
            TreeNode curr = queue.remove();
            if (curr == null) {
                res.add(level);
                level = new ArrayList<>();
                if (queue.isEmpty())
                    break;
                else
                    queue.add(null);
            } else {
                level.add(curr.val);
                if (curr.left != null)
                    queue.add(curr.left);
                if (curr.right != null)
                    queue.add(curr.right);
            }
        }
        Collections.reverse(res);
        return res;
    }
}
// Also reverse using two pointers.
// int i = 0;
// int j = res.size() - 1;
// while (i < j) {
//     List<Integer> temp = res.get(i);
//     res.set(i, res.get(j));
//     res.set(j, temp);
//     i++;
//     j--;
// }
```

---

[View on LeetCode](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/)