/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        ArrayList<Integer> arr=new ArrayList<>();
        if(root==null) return "";
        q.offer(root);
        int min=-100000;
        while(!q.isEmpty()){
             int size=q.size();
             for(int i=0;i<size;i++){
                 TreeNode l=q.peek();
                 q.remove();
                 if(l!=null){
                     q.offer(l.left);
                     q.offer(l.right);
                     arr.add(l.val);
                }
                else{
                    arr.add(min);
                }
                }
             }
             String result="";
             int g=0;
             for(int i=arr.size()-1;i>=0;i--){
                if(arr.get(i)!=min){
                    g=i;
                    break;
                }
             }
             for(int i=0;i<g;i++){
                if(arr.get(i)!=min){
                  result=result+String.valueOf(arr.get(i))+","; 
                }else{
                    result=result+"null,";
                }
             }
            if(arr.get(g)!=min){
                  result=result+String.valueOf(arr.get(g)); 
                }else{
                    result=result+"null";
            }
            return result;
        }
    
    class Pair{
        int leftnode;
        int rightnode;
        TreeNode node;
        Pair(TreeNode node,int left,int right){
            this.node=node;
            this.leftnode=left;
            this.rightnode=right;
        }
    }
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<Pair> q=new LinkedList<>();
        String[] numbers=data.split(",");
        if(data.isEmpty()) return null;
        TreeNode newroot=new TreeNode(Integer.parseInt(numbers[0]));
        q.offer(new Pair(newroot,0,0));
        for(int i=1;i<numbers.length;i++){
            TreeNode newNode=null;
             if(numbers[i].equals("null")){
                newNode=null;
             }else{
                newNode=new TreeNode(Integer.valueOf(numbers[i]));
                q.offer(new Pair(newNode,0,0));
             }
              TreeNode l=q.peek().node;
               int leftnode=q.peek().leftnode;
               int rightnode=q.peek().rightnode;
               if(q.peek().leftnode!=1){
                q.peek().node.left=newNode;
                q.peek().leftnode=1;
               }else{
                q.peek().node.right=newNode;
                q.peek().rightnode=1;
               }
               if(q.peek().leftnode==1 && q.peek().rightnode==1){
                q.remove();
               }
             
        }
        return newroot;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));