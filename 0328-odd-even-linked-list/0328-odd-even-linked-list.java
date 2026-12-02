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
    public ListNode oddEvenList(ListNode head) {
        ListNode temp=head;
        if(temp==null) return head;
        if(temp.next==null) return head;
        if(temp.next.next==null) return head;
        ListNode tail=head.next;
        ListNode after=head.next;
      while(temp!=null&&temp.next!=null&&tail!=null&&tail.next!=null){
        temp.next=temp.next.next;
        temp=temp.next;
        tail.next=tail.next.next;
        tail=tail.next;
      }
      temp.next=after;
      return head;
    }
}