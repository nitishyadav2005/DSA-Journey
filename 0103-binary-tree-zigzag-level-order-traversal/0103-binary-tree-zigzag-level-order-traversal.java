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
    class Pair{
        TreeNode node;
        int level;
        Pair(TreeNode node, int level){
            this.node = node;
            this.level = level;
        }
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if(root == null) return list;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root,0));
        int curLevel = 0;
        while(q.size()>0){
            Pair front = q.remove();
            TreeNode node = front.node;
            int level = front.level;
            if(front.level != curLevel){
                curLevel++;
                list.add(new ArrayList<>());
            }
            if(level == list.size()) {
                list.add(new ArrayList<>());
            }
            if(level % 2 == 0) {
                list.get(level).add(node.val);
            } 
            else {
                list.get(level).add(0, node.val);
            }

            //list.get(curLevel).add(node.val);
            if(node.left != null) q.add(new Pair(node.left, level + 1));
            if(node.right != null) q.add(new Pair(node.right, level + 1));
        }
        return list;
    }
}