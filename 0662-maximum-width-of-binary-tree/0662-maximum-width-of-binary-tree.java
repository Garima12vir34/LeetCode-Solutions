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
    public int widthOfBinaryTree(TreeNode root) {
       class Pair{
        int level;
        TreeNode node;
        Pair(int level,TreeNode node){
            this.level=level;
            this.node=node;
        }
       }
       Queue<Pair> q=new LinkedList<>();
       int result=Integer.MIN_VALUE;
       q.offer(new Pair(0,root));
       while(!q.isEmpty()){
        ArrayList<Pair> arr=new ArrayList<>(); 
          while(!q.isEmpty()){
             TreeNode l=q.peek().node;
             int level= q.peek().level;
             arr.add(new Pair(level,l));
             q.poll();
          }
          for(int i=0;i<arr.size();i++){
            if(arr.get(i).node.left!=null){
               q.offer(new Pair(2*arr.get(i).level+1,arr.get(i).node.left));
            }
            
            if(arr.get(i).node.right!=null){
               q.offer(new Pair(2*arr.get(i).level+2,arr.get(i).node.right));
            }
            
          }
         result=Math.max(result,(arr.get(arr.size()-1)).level-(arr.get(0)).level+1);
       } 
       return result;
    }
}