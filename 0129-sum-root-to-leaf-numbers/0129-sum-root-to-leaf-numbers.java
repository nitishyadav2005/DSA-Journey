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
    static void Paths(TreeNode root, ArrayList<String> ans, String path) {
        if(root == null) return;
        path += root.val;
        if(root.left == null && root.right == null){
            ans.add(path);
            return;
        }
        Paths(root.left, ans, path);
        Paths(root.right, ans, path);
        }
    public int sumNumbers(TreeNode root) {
        ArrayList<String> ans = new ArrayList<>();
        Paths(root, ans, "");
        int sum = 0;
        for(int i=0; i<ans.size(); i++){
            sum += Integer.valueOf(ans.get(i));
        }
        return sum;
    }
}