class BrowserHistory {
    class Node {
        String data;
        Node next;
        Node prev;
    
       public Node(String data){
            this.data=data;
       }
    }
    Node head;
    Node temp;
    public BrowserHistory(String homepage) {
        head=new Node(homepage);
        head.prev=null;
        head.next=null;
         temp=head;
    }
    
    public void visit(String url) {
       Node newNode=new Node(url);
       newNode.prev=temp;
       temp.next=newNode;
       newNode.next=null;
       temp=temp.next;
    }
    public String back(int steps) {
        int count=steps;
        while(temp.prev!=null&&count!=0){
          temp=temp.prev;
          count--;
        }
        return temp.data;
    }
    
    public String forward(int steps) {
        int count=steps;
         while(temp.next!=null&&count!=0){
            temp=temp.next;
            count--;
         }
         return temp.data;
    }
    
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */