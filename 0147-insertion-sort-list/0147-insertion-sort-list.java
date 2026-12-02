/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode insertionSortList(ListNode head) {
        if(head==null) return null;
        if(head.next==null) return head;
        ListNode dummyNode=new ListNode(-1);
        ListNode t1=head.next;
        dummyNode.next=head;
        ListNode temp=dummyNode.next;
        temp.next=null;
        while(t1!=null){
            if(t1.val>temp.val){
             ListNode g=temp;
             ListNode prev=temp;
              while(g!=null && t1.val>g.val){
                prev=g;
                g=g.next;
              }
              ListNode l=t1.next;
              prev.next=t1;
              t1.next=g;
              t1=l;
            }else{
              ListNode l=t1.next;
              dummyNode.next=t1;
              t1.next=temp;
              temp=t1;
              t1=l;
              
            }
        }
        return dummyNode.next;
    }
}