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
    public List<Integer> postorderTraversal(TreeNode root) {
        ArrayList<Integer> arr=new ArrayList<>();
        Stack<TreeNode> st1=new Stack<>();
        Stack<TreeNode> st2=new Stack<>();
        st1.push(root);
        if(root==null) return arr;
        while(!st1.isEmpty()){
            st2.push(st1.peek());
            TreeNode current=st1.pop();
            if(current.left!=null) st1.push(current.left);
            if(current.right!=null) st1.push(current.right);
        }
      while(!st2.isEmpty()){
        arr.add(st2.pop().val);
      }
      return arr;
    }
}