
// class Solution {
//      static void traversal(TreeNode root, ArrayList<Integer> ans ) {
//         if(root == null) return;
//         traversal(root.left, ans);
//         ans.add(root.val);
//         traversal(root.right, ans);
//     }
//     public List<Integer> inorderTraversal(TreeNode root) {
//          ArrayList<Integer> ans = new ArrayList<>();
//         traversal(root, ans);
//         return ans;
//     }
// }
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
        TreeNode cur = root;
        while(st.size()>0 || cur!= null){
            if(cur != null){
                if(cur.left != null){
                    st.push(cur);
                    cur = cur.left;
                } else{
                    ans.add(cur.val);
                    cur = cur.right;
                }
            } else{
                TreeNode top = st.pop();
                ans.add(top.val);
                cur = top.right;
            }
        }
        
        return ans;
    }
}