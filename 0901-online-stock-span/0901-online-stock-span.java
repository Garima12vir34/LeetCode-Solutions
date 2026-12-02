class StockSpanner {
    class pair{
        int first;
        int second;
        pair(int first,int second){
            this.first=first;
            this.second=second;
        }
    }
    Stack<pair> st=new Stack<>();
    int i=0;
    public StockSpanner() {     
    }
    
    public int next(int price) {
        while(!st.isEmpty()&&st.peek().first<=price){
            st.pop();
        }
        int ans=st.isEmpty()?i-(-1):i-st.peek().second;
        st.push(new pair(price,i));
        i++;
        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */