class Solution {
   public int[] psel(int[] arr){
    Stack<Integer> st=new Stack<>();
    int[] pse=new int[arr.length];
    for(int i=0;i<arr.length;i++){
       while(!st.isEmpty()&&arr[i]<arr[st.peek()]){
          st.pop();
       }
       pse[i]=st.isEmpty()?-1:st.peek();
       st.push(i);
    }
    return pse;
   } 
    public int[] nsel(int[] arr){
    Stack<Integer> st=new Stack<>();
    int[] nse=new int[arr.length];
    for(int i=arr.length-1;i>=0;i--){
       while(!st.isEmpty()&&arr[i]<=arr[st.peek()]){
          st.pop();
       }
       nse[i]=st.isEmpty()?-1:st.peek();
       st.push(i);
    }
    return nse;
   }
   public int sumSubarrayMins(int[] arr) {
   int pse[] = psel(arr);
   int nse[] = nsel(arr);
   long total=0;
   long mod = 1000000007L;
   for(int i=0;i<arr.length;i++){
    long contright= (nse[i]==-1)?arr.length-i:nse[i]-i;
    long contleft= (pse[i]==-1)?i+1:i-pse[i];
    long contribution= (contright*contleft)%mod;
    long conttotal=(contribution*arr[i])%mod;
    total=(total+conttotal)%mod;
   }
   return (int) total;
    }
}