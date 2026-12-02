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
    public ListNode removeElements(ListNode head, int val) {
        ListNode temp=head;
        ListNode prev=null;
        while(temp!=null){
            while(temp!=null&&temp.val!=val){
                prev=temp;
            temp=temp.next;
        }
        if (temp == null) break;   
        if(prev==null){
            head=temp.next;

            temp=head;
        }
        if(prev!=null){
    
        ListNode dup =temp;
        prev.next=temp.next;
        temp=temp.next;
        dup.next=null;
        }
        
    }
          return head;
    }}