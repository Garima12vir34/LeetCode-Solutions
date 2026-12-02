class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> st=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            st.add(nums[i]);
        }
        int maxlength=0;
        for(int num:st){
            if(!st.contains(num-1)){
               int n=num;
               int l=1;
               while(st.contains(n+l)){
                l++;
               }
               maxlength=Math.max(maxlength,l);
            }
            }
            return maxlength;
}
}