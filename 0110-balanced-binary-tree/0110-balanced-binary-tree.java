
class Solution {
    public int height(TreeNode root){
        if(root==null) return 0;
        if(root.left==null&&root.right==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null) return true;
        if(root.left==null&&root.right==null) return true;
        int leftheight=height(root.left);
        if(root.left!=null) leftheight++;
        int rightheight=height(root.right);
        if(root.right!=null) rightheight++;
        if(leftheight-rightheight>1||rightheight-leftheight>1) return false;
        return isBalanced(root.left)&&isBalanced(root.right);

    }
}