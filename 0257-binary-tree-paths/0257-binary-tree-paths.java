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
    public void path(ArrayList<String> result,TreeNode root, ArrayList<Integer> arr){
        if(root==null) return;
        arr.add(root.val);
        if(root.left==null && root.right==null){
            String newstr = "";
            for(int i=0;i<arr.size()-1;i++){
                newstr=newstr+String.valueOf(arr.get(i))+"->";
            }
            newstr=newstr+String.valueOf(arr.get(arr.size()-1));
            result.add(newstr);
        }else{
        path(result,root.left,arr);
        path(result,root.right,arr);
        }
        arr.remove(arr.size()-1);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        ArrayList<String> result=new ArrayList<>();
        ArrayList<Integer> arr=new ArrayList<>();
        if(root==null) return result;
        path(result,root,arr);
        return result;
    }
}