import java.util.*;
class MinStack {
    class Node{
        Long data;
        Node next;
        Long min;
        Node(Long val){
            this.data=val;
        }
    }
    Node head=null;
    public MinStack() {
        
    }
    
    public void push(long value) {
       Node newNode=new Node(value);
       if(head==null){
          head=newNode;
          newNode.next=null;
          newNode.min=value;
       } else{
          newNode.next=head;
          head=newNode;
          newNode.min=Math.min(value,head.next.min);
       }
    }
    
    public void pop() {
       if(head!=null) head=head.next;
    }
    
    public long top() {
        return head.data;
    }
    
    public long getMin() {
        return head.min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */