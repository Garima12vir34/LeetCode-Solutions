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
    public ListNode reverse(ListNode head){
        if(head==null) return null;
        if(head.next==null) return head;
     ListNode temp1=head;
     ListNode front=head.next;
     ListNode prev=null;
     while(temp1!=null){
        temp1.next=prev;
        prev=temp1;
        temp1=front;
      if(front!=null)  front=front.next;
     }
     head=prev;
     return head;
    }
    public boolean isPalindrome(ListNode head) {
        ListNode temp=head;
        ListNode fast=head;
        ListNode slow=head;
        int count=0;
        if(head==null) return true;
        if(head.next==null) return true;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        temp=head;
        if(count%2==0){
          while(fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
          }
          ListNode l=reverse(slow.next);
          while(l!=null){
            if(temp.val!=l.val) return false;
            temp=temp.next;
            l=l.next;
        }}
        else{
          while(fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
          }
          ListNode l=reverse(slow.next);
          while(l!=null){
            if(temp.val!=l.val) return false;
            temp=temp.next;
            l=l.next;
        }}
        return true;
    }

}