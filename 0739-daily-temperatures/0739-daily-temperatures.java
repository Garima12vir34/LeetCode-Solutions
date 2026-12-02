class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        int[] temp = new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty()){
               if(temperatures[st.peek()]>temperatures[i]){
                break;
               }else{
                st.pop();
               }
            }
            temp[i]=st.isEmpty()?0:st.peek()-i;
            st.push(i);
        }
        return temp;
    }
}