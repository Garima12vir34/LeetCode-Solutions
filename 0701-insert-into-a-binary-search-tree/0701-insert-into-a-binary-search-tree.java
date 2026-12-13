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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode newNode=new TreeNode(val);
        TreeNode l=root;
        TreeNode g=root;
        if(root==null) return newNode;
        while(g!=null){
            if(val>g.val){
                l=g;
                g=g.right;
            }else{
                l=g;
                g=g.left;
            }
        }
        if(l.val>val){
            l.left=newNode;
        }else{
            l.right=newNode;
        }
        return root;
    }
}