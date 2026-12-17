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
    static int maxlevel(TreeNode root){
        if(root == null) return 0;
        return 1+ Math.max(maxlevel(root.left), maxlevel(root.right));
    }
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true;

        int l1 = maxlevel(root.left);
        int l2 = maxlevel(root.right);

        if(Math.abs(l1-l2) > 1) return false;

        return isBalanced(root.left) && isBalanced(root.right);
    }
}