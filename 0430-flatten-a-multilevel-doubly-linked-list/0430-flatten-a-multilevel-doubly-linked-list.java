/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution { 
    public Node flatten(Node head) {
       Node curr=head;
       while(curr!=null){
        if(curr.child!=null){
            Node l=curr.next;
            Node k=flatten(curr.child);
            curr.next=k;
            k.prev=curr;
            curr.child=null;
            while(curr.next!=null){
                curr=curr.next;
            }
            curr.next=l;
            if(l==null) break;
            curr.next.prev=curr;
            curr=l;
            continue;
        }
        curr=curr.next;
       }
       return head;
    }
}