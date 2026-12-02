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
import java.util.*;
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null) return null;
        if(head.next==null) return head;
        ListNode temp=head;
        ListNode tail=head;
        ListNode prev= head;
        int count=1;
        while(tail.next!=null){
         tail=tail.next;
         count++;
        }
        int times=k%count;
        if(times==0){
            return head;
        }
        int l=count-times-1;
        while(l!=0){
            temp=temp.next;
            l--;
        }
        prev=temp.next;
        temp.next=null; 
        tail.next=head;
        return prev;

    }
}