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
    public void parentmap(HashMap<TreeNode,TreeNode> map,TreeNode root){
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        map.put(root,null);
        while(!q.isEmpty()){
            TreeNode l=q.peek();
            q.remove();
            if(l.left!=null){
                q.offer(l.left);
                map.put(l.left,l);
            }
            if(l.right!=null){
                q.offer(l.right);
                map.put(l.right,l);
            }
        }
    }
    public TreeNode findNode(int start, TreeNode root){
        if(root==null) return null;
        if(root.val==start) return root;
        TreeNode left=findNode(start,root.left);
        if(left!=null) return left;
        return findNode(start,root.right);
    }
    public int amountOfTime(TreeNode root, int start) {
        HashMap<TreeNode,TreeNode> map=new HashMap<>();
        parentmap(map,root);
        Queue<TreeNode> q=new LinkedList<>();
        HashSet<TreeNode> visited=new HashSet<>();
        TreeNode g=findNode(start,root);
        q.offer(g);
        visited.add(g);
        int result=0;
        while(!q.isEmpty()){
          int kills=0;
          int size=q.size();
          for(int i=0;i<size;i++){
            TreeNode l= q.peek();
            q.remove();
            if(l.left!=null && !visited.contains(l.left)){
                kills++;
                visited.add(l.left);
                q.offer(l.left);
            }
            if(l.right!=null && !visited.contains(l.right)){
                kills++;
                visited.add(l.right);
                q.offer(l.right);
            }
            if(map.get(l)!=null && !visited.contains(map.get(l))){
                kills++;
                visited.add(map.get(l));
                q.offer(map.get(l));
            }
          }
          if(kills>0){
            result++;
          }
        }
        return result;
    }
}