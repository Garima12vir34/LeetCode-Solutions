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
class BSTIterator {

    public BSTIterator(TreeNode root) {
        TreeNode m=root;
        while(m!=null){
        st.push(m);
        m=m.left;
    }
    }
    Stack<TreeNode> st=new Stack<>();
    public int next() {
        TreeNode l=st.pop();
        TreeNode temp=l;
        int ans=l.val;
        TreeNode curr=l.right;
        while(curr!=null){
            st.push(curr);
            curr=curr.left;
        }
        return ans;
    }
    
    public boolean hasNext() {
        return !st.isEmpty();
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */