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
    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode curr=root;
        TreeNode prev=null;
        while(curr!=null && curr.val!=key){
          prev=curr;
           curr=curr.val>key ? curr.left:curr.right;
        }
        if(curr==null){
            return root;
        }
        TreeNode replacement;
        if(curr.left==null){
            replacement=curr.right;
        }else if(curr.right==null){
            replacement=curr.left;
        }else{
            TreeNode rightmost=curr.left;
            while(rightmost.right!=null){
                rightmost=rightmost.right;
            }
            rightmost.right=curr.right;
            replacement=curr.left;
        }
        if(prev==null) return replacement;
        else if(prev.left==curr) prev.left=replacement;
        else prev.right=replacement;
        return root;
    }
}