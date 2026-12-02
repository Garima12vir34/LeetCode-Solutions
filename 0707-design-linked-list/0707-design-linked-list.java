class MyLinkedList {
    ListNode head;
    int size;
    class ListNode{
        ListNode next;
        int val;
        ListNode(int val,ListNode next){
            this.val=val;
            this.next=next;
        }
    }
    public MyLinkedList() {
        head=null;
        size=0;
    }
    
    public int get(int index) {
       if(head==null) return -1; 
       if(index>=size) return -1;
       ListNode temp=head;
       int count=-1;
       while(temp!=null){
          count++;
          if(count==index){
            break;
          }
          temp=temp.next;
       }
       return temp.val;
    }
    
    public void addAtHead(int val) {
         ListNode temp=new ListNode(val,head);
          head=temp;
           size++;
           return;
    }
    
    public void addAtTail(int val) {
        ListNode temp=new ListNode(val,null);
        if(head==null) {addAtHead(val);
        return;}
        ListNode imp=head;

        while(imp.next!=null){
            imp=imp.next;
        }
        imp.next=temp;
        size++;
        return;
    }
    
    public void addAtIndex(int index, int val) {
        if(index==0){
            addAtHead(val);
            return;
        }
        if(index==size){
            addAtTail(val);
            return;
        }
        if(index>size){
            return;
        }
        ListNode newNode=new ListNode(val,null);
        int count=-1;
        ListNode temp=head;
        while(temp!=null){
            count++;
            if(count==index-1){
                break;
            }
            temp=temp.next;
        }
        newNode.next=temp.next;
        temp.next=newNode;
        size++;
        return;

    }
    
    public void deleteAtIndex(int index) {
        if(head==null) return;
        if(index>=size) return;
        if(index==0) {
            ListNode prev=head;
            head=head.next;
            prev.next=null;
            return;
        }
        ListNode temp=head;
        int count=-1;
        while(temp!=null){
            count++;
            if(count==index-1){
                break;
            }
            temp=temp.next;
        }
        ListNode current=temp.next;
        temp.next=temp.next.next;
        current.next=null;
        size--;
        return;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */