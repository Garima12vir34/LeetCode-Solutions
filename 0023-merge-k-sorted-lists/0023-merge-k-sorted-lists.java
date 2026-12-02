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
    public ListNode mergeTwoLists(ListNode list1,ListNode list2){
        if(list1==null&&list2==null) return null;
        if(list1==null) return list2;
        if(list2==null) return list1;
        ListNode t1=list1;
        ListNode t2=list2;
        ListNode dummyNode=new ListNode(-1,null);
        ListNode temp=dummyNode;
        while(t1!=null||t2!=null){
            if(t1==null&&t2!=null){
                temp.next=t2;
                break;
            }
            if(t2==null&&t1!=null){
                temp.next=t1;
                break;
            }
            if(t1.val>=t2.val){
                temp.next=t2;
                t2=t2.next;
                temp=temp.next;
                temp.next=null;
            }else{
               temp.next=t1;
                t1=t1.next;
                temp=temp.next;
                temp.next=null; 
            }
        }
        ListNode head=dummyNode.next;
        return head;
    }


    public ListNode mergeKLists(ListNode[] lists) {
       if(lists.length==0) return null;
       if(lists.length==1) return lists[0];
       for(int i=0;i<lists.length-1;i++){
          ListNode head= mergeTwoLists(lists[i],lists[i+1]);
          lists[i+1]=head;
       } 
       return lists[lists.length-1]; 
    }
}