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
        ListNode temp=head;
        ListNode prev=null;
        ListNode after=head.next;
        while(temp!=null){
          temp.next=prev;
          prev=temp;
          temp=after;
          if(after!=null) after=after.next;
        }
        return prev;
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode temp1=reverse(l1);
        ListNode temp2=reverse(l2);
        ListNode t1=temp1;
        ListNode t2=temp2;
        ListNode dummyNode = new ListNode(-1);
        ListNode temp=dummyNode;
        int carry=0;
        while(t1!=null && t2!=null){
          int n=t1.val+t2.val+carry;
          if(n>9){
            ListNode newNode=new ListNode(n%10);
            temp.next=newNode;
            temp=temp.next;
            carry=1;
          }else{
            ListNode newNode=new ListNode(n);
            temp.next=newNode;
            temp=temp.next;
            carry=0;
          }
          t1=t1.next;
          t2=t2.next;
        }
        while(t1!=null){
            int n=t1.val+carry;
             if(n>9){
            ListNode newNode=new ListNode(n%10);
            temp.next=newNode;
            temp=temp.next;
            carry=1;
          }else{
            ListNode newNode=new ListNode(n);
            temp.next=newNode;
            temp=temp.next;
            carry=0;
          }
          t1=t1.next;
        }
         while(t2!=null){
            int n=t2.val+carry;
             if(n>9){
            ListNode newNode=new ListNode(n%10);
            temp.next=newNode;
            temp=temp.next;
            carry=1;
          }else{
            ListNode newNode=new ListNode(n);
            temp.next=newNode;
            temp=temp.next;
            carry=0;
          }
          t2=t2.next;
        }
        if(carry>0){
            ListNode l=new ListNode(carry);
            temp.next=l;
        }
        ListNode x= dummyNode.next;
        dummyNode.next=null;
        return reverse(x);
    }
}