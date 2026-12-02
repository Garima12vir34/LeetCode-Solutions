/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null) return null;
        Node temp=head;
        Node dummyNode = new Node(-1,null);
        Node temp1=dummyNode;
        HashMap<Node,Node> st=new HashMap<>();
        while(temp!=null){
           Node newNode=new Node(temp.val,null);
           temp1.next=newNode; 
           st.put(temp,newNode);
           temp=temp.next;
           temp1=temp1.next;
        }
        temp=head;
        temp1=dummyNode.next;
        while(temp!=null){
           Node ranNode=temp.random;
           if(st.containsKey(ranNode)){
            temp1.random=st.get(ranNode);
           }else{
            temp1.random=null;
           }
           temp1=temp1.next;
           temp=temp.next;
        }
        return dummyNode.next;
    }
}