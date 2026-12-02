class Solution {
    public static TreeNode inverttree(TreeNode root){
        if(root==null) return null;
        if(root.left==null&&root.right==null) return root;
        TreeNode temp=root.left;
        root.left=root.right;
        root.right=temp;
        inverttree(root.left);
        inverttree(root.right);
        return root;
    }
    public static boolean sametree(TreeNode root,TreeNode sroot){
        if(root==null&&sroot==null) return true;
        if(root!=null&&sroot==null) return false;
        if(root==null&&sroot!=null) return false;
        if (root.val != sroot.val) return false;
        return sametree(root.left,sroot.left)&& sametree(root.right,sroot.right);
    }
    public boolean isSymmetric(TreeNode root) {
       if(root==null) return true;
       if(root.left==null&&root.right==null) return true;
       inverttree(root.left);
       return sametree(root.left,root.right);
        
    }
}