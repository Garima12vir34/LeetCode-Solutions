class Solution {
 public void permutations(int[] nums,int indx , List<List<Integer>> ans,List<Integer> st,HashMap<Integer,Integer> map){
    if(st.size()==nums.length){
        ans.add(new ArrayList<>(st));
        return;
    }
    for(int i=0;i<nums.length;i++){
      if(map.get(nums[i])>0){
        st.add(nums[i]);
        map.put(nums[i],map.get(nums[i])-1);
         permutations(nums,i+1,ans,st,map);
         st.remove(Integer.valueOf(nums[i]));
         map.put(nums[i],map.get(nums[i])+1);
      }
    
    }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
          map.put(nums[i],1);
        }
        permutations(nums,0,ans , new ArrayList<>(),map);
        return ans;
    }
}