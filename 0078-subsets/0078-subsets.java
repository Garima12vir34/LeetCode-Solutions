class Solution {
    public void subset(int[] nums,int indx,List<List<Integer>> ans,List<Integer> st){
        if(indx==nums.length){
            ans.add(new ArrayList<>(st));
            return;
        }
        st.add(nums[indx]);
        subset(nums,indx+1,ans,st);
        st.remove(Integer.valueOf(nums[indx]));
        subset(nums,indx+1,ans,st);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        subset(nums,0,ans,new ArrayList<>());
        return ans;
    }
}