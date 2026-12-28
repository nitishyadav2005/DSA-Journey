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
    public TreeNode bstFromPreorder(int[] preorder) {
        int m = preorder.length;
        int [] in = Arrays.copyOf(preorder, m);
        Arrays.sort(in);
        int n = in.length;
        return build(0, n-1, 0, n-1, preorder, in);

    }
    public TreeNode build(int pLo, int pHi, int inLo, int inHi, int[] preorder, int[] inorder){
        if(pLo > pHi || inLo > inHi) return null;
        int r = 0;
        int val = preorder[pLo];
        TreeNode root = new TreeNode(val);
        for(int i=inLo; i<= inHi; i++){
            if(inorder[i] == val){
                r = i;
                break;
            }
        }
        int cnt = r - inLo;
        root.left = build(pLo+1, pLo+cnt, inLo, r-1, preorder, inorder);
        root.right = build(pLo+cnt+1, pHi, r+1,inHi, preorder, inorder);
        return root;
    }
}