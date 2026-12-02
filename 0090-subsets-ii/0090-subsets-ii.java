class Solution {
    public void subset(int[] nums,int indx,List<Integer> st,List<List<Integer>> ans){
            ans.add(new ArrayList<>(st));
           for(int i=indx;i<nums.length;i++){
            if(i>indx&&nums[i]==nums[i-1]) continue;
            st.add(nums[i]);
            subset(nums,i+1,st,ans);
            st.remove(Integer.valueOf(nums[i]));
           }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
        subset(nums,0,new ArrayList<>(),ans);
        return ans;
    }
}