/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        if(head==null) return false;
        HashSet<ListNode> st=new HashSet<>();
        ListNode temp1=head;
        while(temp1!=null){
           if(st.contains(temp1)){
            return true;
           }
           st.add(temp1);
           temp1=temp1.next;
        }
       
      return false;  
    }
}