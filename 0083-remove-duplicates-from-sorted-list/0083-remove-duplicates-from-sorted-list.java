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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null) return head;
        if(head.next==null) return head;
        ListNode temp=head;
        while(temp!=null&&temp.next!=null){
         if(temp.val==temp.next.val){
            ListNode front=temp.next;
            temp.next=front.next;
            front.next=null;
         }else{
            temp=temp.next;
         }
        }
        return head;
    }
}