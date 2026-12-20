/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    static boolean exist(TreeNode root, int p){
        if(root == null) return false;;
        if(root.val == p) return true;
        return exist(root.left, p) || exist(root.right, p);
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;
        if(root.val == p.val || root.val == q.val) return root;
        boolean pLiesInLeft = exist(root.left, p.val);
        boolean qLiesInLeft = exist(root.left, q.val);
        if(pLiesInLeft && qLiesInLeft) return lowestCommonAncestor(root.left, p, q);
        else if(!pLiesInLeft && !qLiesInLeft) return lowestCommonAncestor(root.right, p, q);
        else return root;
    }
}