/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public void distanceK(TreeNode root,HashMap<TreeNode,TreeNode> map){
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        map.put(root,null);
        while(!q.isEmpty()){
            TreeNode l=q.peek();
            q.remove(q.peek());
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
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
       HashMap<TreeNode,TreeNode> map=new HashMap<>();
       distanceK(root,map);
       ArrayList<Integer> arr=new ArrayList<>();
       HashSet<TreeNode> visited=new HashSet<>();
       Queue<TreeNode> q=new LinkedList<>();
       int distance=0;
       q.offer(target);
       visited.add(target);
       while(!q.isEmpty()){
         int size=q.size();
          if(distance==k){
                    while(!q.isEmpty()){
                      TreeNode m=q.peek();
                      arr.add(m.val);
                      q.remove();
                    }
                    break;
          } 
         for(int i=0;i<size;i++){
           TreeNode l= q.peek();
           q.remove();
           if(l.left!=null && !visited.contains(l.left)){
            q.offer(l.left);
            visited.add(l.left);
           }
           if(l.right!=null && !visited.contains(l.right)){
            q.offer(l.right);
            visited.add(l.right);
           }
           if(map.get(l)!=null && !visited.contains(map.get(l))){
            q.offer(map.get(l));
            visited.add(map.get(l));
           }
         } 
         distance++;
    }
    return arr;
    }
}