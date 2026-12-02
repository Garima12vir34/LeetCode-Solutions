class Solution {
    public boolean contains(TreeNode root, TreeNode x){
        if(root==null) return false;
        if(root==x) return true;
        return contains(root.left,x)||contains(root.right,x);
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(p==root||q==root) return root;
        if(p==q) return p;
        boolean leftcon=contains(root.left,p);
        boolean rightcon=contains(root.right,q);
        if(leftcon && rightcon) return root;
        if(leftcon && !rightcon) return lowestCommonAncestor(root.left,p,q);
        if(!leftcon && rightcon) return lowestCommonAncestor(root.right,p,q);
        if(!leftcon && !rightcon) return root;
        return null;
    }
}