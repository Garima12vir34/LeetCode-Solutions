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
    public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> arr=new ArrayList<>();
        Stack<TreeNode> st=new Stack<>();
        if(root==null) return arr;
        TreeNode curr=root;
        while(curr!=null || !st.isEmpty()){
          while(curr!=null) {
           st.push(curr);
            curr=curr.left;
          }
          curr=st.peek();
           arr.add(st.pop().val);
           curr=curr.right;
          }
        
        return arr;
    }
}