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