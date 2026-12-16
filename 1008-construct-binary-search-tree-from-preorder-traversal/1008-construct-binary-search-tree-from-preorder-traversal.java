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
    public TreeNode bt(int[] preorder,int[] inorder){
        if(preorder.length==0) return null;
        TreeNode newroot=new TreeNode(preorder[0]);
        int i=0;
        for(i=0;i<inorder.length;i++){
            if(inorder[i]==preorder[0]) break;
        }
        TreeNode left=bt(Arrays.copyOfRange(preorder, 1, i+1),Arrays.copyOfRange(inorder, 0, i));
        TreeNode right=bt(Arrays.copyOfRange(preorder, i+1, preorder.length),Arrays.copyOfRange(inorder,i+1,inorder.length));
        newroot.left=left;
        newroot.right=right;
        return newroot;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
        int inorder[]=Arrays.copyOf(preorder,preorder.length);
        Arrays.sort(inorder);
        TreeNode newrootbt=bt(preorder,inorder);
        return newrootbt;
    }
}