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
    int ans = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {

        helper(root);
        return ans;
    }

    int helper(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int l = helper(node.left);
        int r = helper(node.right);
        l=Math.max(l,0);
        r=Math.max(r,0);
        int max = l + r + node.val;
        ans = Math.max(ans, max);
        return Math.max(l, r) + node.val;
    }
}