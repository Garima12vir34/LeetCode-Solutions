class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int l=0;
        int r=0;
        int count=0;
        while(r<nums.length){
         if(map.containsKey(nums[r])){
            map.put(nums[r],map.get(nums[r])+1);
         }else{
            map.put(nums[r],1);
         }
         while(map.size()>k){
            map.put(nums[l],map.get(nums[l])-1);
            if(map.get(nums[l])==0){
                map.remove(nums[l]);
            }
            l++;
         }
         count=count+(r-l+1);
         r++;
        }
         HashMap<Integer,Integer> st=new HashMap<>();
        int left=0;
        int right=0;
        int count1=0;
        while(right<nums.length){
         if(st.containsKey(nums[right])){
            st.put(nums[right],st.get(nums[right])+1);
         }else{
            st.put(nums[right],1);
         }
         while(st.size()>(k-1)){
            st.put(nums[left],st.get(nums[left])-1);
            if(st.get(nums[left])==0){
                st.remove(nums[left]);
            }
            left++;
         }
         count1=count1+(right-left+1);
         right++;
        } 
        return count-count1;
    }
}