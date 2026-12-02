class Solution {
      public int[] psel(int[] nums){
     Stack<Integer> st=new Stack<>();
     int[] pse=new int[nums.length];
    for(int i=0;i<nums.length;i++){
       while(!st.isEmpty()&&nums[i]<nums[st.peek()]){
          st.pop();
       }
       pse[i]=st.isEmpty()?-1:st.peek();
       st.push(i);
    }
    return pse;
   } 
    public int[] nsel(int[] nums){
    Stack<Integer> st=new Stack<>();
    int[] nse=new int[nums.length];
    for(int i=nums.length-1;i>=0;i--){
       while(!st.isEmpty()&&nums[i]<=nums[st.peek()]){
          st.pop();
       }
       nse[i]=st.isEmpty()?-1:st.peek();
       st.push(i);
    }
    return nse;
   }public int[] pgel(int[] nums){
    Stack<Integer> st=new Stack<>();
    int[] pge=new int[nums.length];
    for(int i=0;i<nums.length;i++){
       while(!st.isEmpty()&& nums[i]>nums[st.peek()]){
          st.pop();
       }
       pge[i]=st.isEmpty()?-1:st.peek();
       st.push(i);
    }
    return pge;
   } 
    public int[] ngel(int[] nums){
    Stack<Integer> st=new Stack<>();
    int[] nge=new int[nums.length];
    for(int i=nums.length-1;i>=0;i--){
       while(!st.isEmpty()&&nums[i]>=nums[st.peek()]){
          st.pop();
       }
       nge[i]=st.isEmpty()?-1:st.peek();
       st.push(i);
    }
    return nge;
   } 
    public long subArrayRanges(int[] nums) {
    int pse[] = psel(nums);
    int nse[] = nsel(nums);
    int nge[]=  ngel(nums);
    int pge[]=  pgel(nums);
    long totalmin=0;
    long totalmax=0;
   for(int i=0;i<nums.length;i++){
    long contright= (nse[i]==-1)?nums.length-i:nse[i]-i;
    long contleft= (pse[i]==-1)?i+1:i-pse[i];
    long contribution= (contright*contleft);
    long conttotal=(contribution*nums[i]);
    totalmin=(totalmin+conttotal);
    long contrightmax= (nge[i]==-1)?nums.length-i:nge[i]-i;
    long contleftmax= (pge[i]==-1)?i+1:i-pge[i];
    long contributionmax= (contrightmax*contleftmax);
    long conttotalmax=(contributionmax*nums[i]);
    totalmax=(totalmax+conttotalmax);
   }
   return  (totalmax-totalmin);
    }
}