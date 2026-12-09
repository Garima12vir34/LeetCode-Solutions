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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if(postorder.length==0) return null;
        TreeNode root=new TreeNode(postorder[postorder.length-1]);
        int newroot=postorder[postorder.length-1];
        int i=0;
        for (i=0;i<inorder.length;i++){
            if(inorder[i]==newroot){
                break;
            }
        }
        int[] newleftinorder=Arrays.copyOfRange(inorder,0,i);
        int[] newrightinorder=Arrays.copyOfRange(inorder,i+1,inorder.length);
        int[] newleftpostorder=Arrays.copyOfRange(postorder,0,i);
        int[] newrightpostorder=Arrays.copyOfRange(postorder,i,postorder.length-1);
        TreeNode newleft=buildTree(newleftinorder,newleftpostorder);
        TreeNode newright=buildTree(newrightinorder,newrightpostorder);
        root.left=newleft;
        root.right=newright;
        return root;
       
    }
}