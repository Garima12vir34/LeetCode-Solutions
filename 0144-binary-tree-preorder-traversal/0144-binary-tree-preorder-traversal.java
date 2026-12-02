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
    public List<Integer> preorderTraversal(TreeNode root) {
        ArrayList<Integer> arr=new ArrayList<>();
        Stack<TreeNode> st=new Stack<>();
        if(root==null) return arr;
        st.push(root);
        while(!st.isEmpty()){
           TreeNode temp=st.peek();
           arr.add(st.peek().val);
           st.pop();
           if(temp.right!=null) st.push(temp.right);
           if(temp.left!=null) st.push(temp.left);
           
        }

        return arr;
    }
}