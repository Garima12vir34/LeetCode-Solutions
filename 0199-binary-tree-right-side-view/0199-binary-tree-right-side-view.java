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
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        ArrayList<Integer> result=new ArrayList<>();
        q.offer(root);
        if(root==null) return result;
        while(!q.isEmpty()){
            ArrayList<TreeNode> arr=new ArrayList<>();
            int n=q.size();
            while(!q.isEmpty()){
                arr.add(q.poll());
            }
            result.add((arr.get(n-1)).val);
            for(int i=0;i<arr.size();i++){
                if((arr.get(i)).left!=null){
                    q.offer((arr.get(i)).left);
                }
                if((arr.get(i)).right!=null){
                    q.offer((arr.get(i)).right);
                }
            }
        }
        return result;
    }
}