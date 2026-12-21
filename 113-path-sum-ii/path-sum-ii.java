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
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        helper(root, targetSum, new ArrayList(), ans);
        return ans;
    }

    void helper(TreeNode node, int target, List curr, List res) {

        if (node == null) {
            return;
        }
        curr.add(node.val);
        int remaining = target - node.val;
        if (remaining == 0 && node.left == null && node.right == null) {
            res.add(new ArrayList<>(curr));

        } else {
            helper(node.left, target - node.val, curr, res);

            helper(node.right, target - node.val, curr, res);
        }

        curr.remove(curr.size() - 1);

    }
}