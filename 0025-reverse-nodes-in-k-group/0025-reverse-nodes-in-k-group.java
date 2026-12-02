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
        ListNode prev=null;
        ListNode temp=head;
        ListNode front=head.next;
        while(temp!=null){
            temp.next=prev;
            prev=temp;
            temp=front;
           if(front!=null) front=front.next;
        }
        head=prev;
        return head;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null) return head;
        if(head.next==null) return head;
        ListNode temp=head;
        ListNode kthNode=head;
        ListNode nextNode=head;
        ListNode newHead=head;
        ListNode prevNode=head;
        while(kthNode!=null){
            int count=1;
            while(count!=k){
                kthNode=kthNode.next;
                 if(kthNode==null&&count<k){
                    prevNode.next=temp;
                    return newHead;
                }
                count++;
            }
            if(count==k){
                if(kthNode!=null) nextNode=kthNode.next;
                if(kthNode!=null) kthNode.next=null;
                if(temp==head) {
                    prevNode=temp;
                    newHead=reverse(temp);
                }
                if(temp!=head){
                   prevNode.next=reverse(temp);
                    prevNode=temp;
                } 

            }
            temp=nextNode;
            kthNode=nextNode;
            
        }
        return newHead;
    }
}