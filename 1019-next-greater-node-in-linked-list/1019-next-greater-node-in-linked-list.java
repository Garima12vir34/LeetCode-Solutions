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
    public int[] nextLargerNodes(ListNode head) {
        ListNode temp=head;
        int count=0;
      while(temp!=null){
        count++;
        temp=temp.next;
      }
      int[] arr=new int[count];
      ListNode l=reverse(head);
      ListNode m=l;
      int n=count-1;
      Stack<Integer> st=new Stack<>();
      while(m!=null){
        if(st.isEmpty()){
           arr[n]=0;
           st.push(m.val);
        }else{
            while(!st.isEmpty() && st.peek()<=m.val){
                st.pop();
            }
            if(st.isEmpty()){
                arr[n]=0;
            }else{
                arr[n]=st.peek();
            }
            st.push(m.val);
        }
        n--;
        m=m.next;
      }
      return arr;
    }
}