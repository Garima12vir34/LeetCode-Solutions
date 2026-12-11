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
    public void Inorder(ArrayList<Integer> inorder,TreeNode root){
        if(root==null) return;
        Inorder(inorder,root.left);
        inorder.add(root.val);
        Inorder(inorder,root.right);
    }
    public int floor(ArrayList<Integer> l,int m){
        int high=l.size()-1;
        int low=0;
        int val=-1;
        while(low<=high){
        int mid=(low+high)/2;
        if(l.get(mid)==m){
             val=l.get(mid);
             break;
        }
        else if(l.get(mid)>m){
            high=mid-1;
        }
        else{
           val=l.get(mid);
           low=mid+1;
        }
        }
        return val;
    }
    public int ciel(ArrayList<Integer> ciel,int g){
        int high=ciel.size()-1;
        int low=0;
        int val=-1;
        while(low<=high){
        int mid=(low+high)/2;
        if(ciel.get(mid)==g){
             val=ciel.get(mid);
             break;
        }
        else if(ciel.get(mid)>g){
            val=ciel.get(mid);
            high=mid-1;
        }
        else{
           low=mid+1;
        }
        }
        return val;
    }
    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        ArrayList<Integer> arr=new ArrayList<>();
        List<List<Integer>> result=new ArrayList<>();
        Inorder(arr,root);
        for(int i=0;i<queries.size();i++){
            int ga=queries.get(i);
            int floor=floor(arr,ga);
            int ciel=ciel(arr,ga);
            ArrayList<Integer> st=new ArrayList<>();
            st.add(floor);
            st.add(ciel);
            result.add(st);
        }
        return result;
    }
}