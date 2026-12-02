
class Solution {
    public int height(TreeNode root){
        if(root==null) return 0;
        if(root.left==null&&root.right==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null) return 0;
        if(root.left==null && root.right==null) return 0;
        int mid=height(root.left)+height(root.right);
        if (root.left!=null) mid++;
        if (root.right!=null) mid++;
        int leftans=diameterOfBinaryTree(root.left);
        int rightans=diameterOfBinaryTree(root.right);
        return Math.max(mid,Math.max(leftans,rightans));
    }
}