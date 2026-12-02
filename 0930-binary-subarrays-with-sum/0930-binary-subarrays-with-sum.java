class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
      int l=0;
      int r=0;
      int numarray=0;
      int count=0;
      while(r<nums.length){
       count=count+nums[r];
       while(count>goal){
        count-=nums[l];
        l++;
       }
       numarray+=r-l+1;
       
       r++;
      }
      if(goal==0) return numarray;
     int right=0;
     int left=0;
     int sum=0;
     int numarray1=0;
      while(right<nums.length){
       sum=sum+nums[right];
       while(sum>goal-1){
        sum-=nums[left];
        left++;
       }
       numarray1+=right-left+1;
       
       right++;
      }
      return numarray-numarray1;
    }
}