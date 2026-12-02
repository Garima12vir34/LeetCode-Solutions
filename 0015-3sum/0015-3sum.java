class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
      Arrays.sort(nums);
     List<List<Integer>> result=new ArrayList<>();
      int l=0;
      int r=0;
      int sum=0;
      for(int i=0;i<nums.length-2;i++){
        if(i>0&&nums[i]==nums[i-1]) continue;
        l=i+1;
        r=nums.length-1;
        while(l<r){
            List<Integer> triplet=new ArrayList<>();
            sum=nums[i]+nums[l]+nums[r];
            if(sum==0){
                triplet.add(nums[l]);
                triplet.add(nums[i]);
                triplet.add(nums[r]);
                result.add(triplet);
                l++;
                r--;
                while(l<r&&nums[l]==nums[l-1]) {l++;}
                while(l<r&&nums[r]==nums[r+1]) {r--;}
            }
            else if(sum>0){
                r--;
            }else {
                l++;
            }
        }
      }
      return result;
    }
}