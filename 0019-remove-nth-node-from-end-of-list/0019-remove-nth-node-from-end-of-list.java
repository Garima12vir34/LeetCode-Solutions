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
    public ListNode removeNthFromEnd(ListNode head, int n) {
     if(head==null) return null;
     int sz=0;
     ListNode curr=head;
     while(curr!=null){ 
        sz++;
        curr=curr.next;
        }
     if(n<=0||n>sz){
        return null;
     }
     if(n==sz){
         head=head.next;
         return head;
     }
     ListNode temp=head;
     for(int i = 1;i<sz-n ;i++){
       temp=temp.next;
     }
     temp.next=temp.next.next;
     return head;
     }
}