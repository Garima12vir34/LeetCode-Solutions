/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        ListNode temp=node;
        ListNode  tempnext=node.next;
       while(tempnext!=null){
        temp.val=temp.next.val;
        if(tempnext.next==null){
            break;
        }
        temp=temp.next;
        tempnext=tempnext.next;
        
       }
       temp.next=null;
       return;
    }
}