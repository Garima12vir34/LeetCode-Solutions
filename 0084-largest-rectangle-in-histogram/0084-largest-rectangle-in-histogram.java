class Solution {
    public int[] nextSmallerElement(int[] arr){
       int n=arr.length;
       int ans[]=new int[arr.length];
       Stack<Integer> st=new Stack<>();
       for(int i=n-1;i>=0;i--){
        while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
          st.pop();
        }
        if(st.isEmpty()){
            ans[i]=n;
            st.push(i);
        }else{
           ans[i]=st.peek();
           st.push(i);
        }
       }
       return ans;
    }
    public int[] prevSmallerElement(int[] arr){
       int n=arr.length;
       int ans[]=new int[arr.length];
        Stack<Integer> st=new Stack<>();
       for(int i=0;i<n;i++){
        while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
          st.pop();
        }
        if(st.isEmpty()){
            ans[i]=-1;
            st.push(i);
        }else{
           ans[i]=st.peek();
           st.push(i);
        }
       }
       return ans;
    }
    public int largestRectangleArea(int[] heights) {
        int[] prev=prevSmallerElement(heights);
        int[] next=nextSmallerElement(heights);
        int result=0;
        int n=heights.length;
        for(int i=0;i<n;i++){
           int left=i-prev[i];
           int right=next[i]-i;
           int total=(left+right-1)*heights[i];
           result=Math.max(result,total);
        }
        return result;
    }
}