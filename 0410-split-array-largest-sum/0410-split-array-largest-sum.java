class Solution {
    public boolean largestSum(int[] nums,int k,int mid){
        int total=0;
        int n=1;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
            if(total>mid){
                total=nums[i];
                n++;
            }
        }
        if(n<=k){
           return true;
        }
        return false;
    }
    public int splitArray(int[] nums, int k) {
      int low=nums[0];
      int high=0;
      int ans=0;
      for(int i=0;i<nums.length;i++){
        if(nums[i]>low){
            low=nums[i];
        }
        high+=nums[i];
      }  
      while(low<=high){
        int mid=(low+high)/2;
        if(largestSum(nums,k,mid)){
            high=mid-1;
            ans=mid;
        }else{
            low=mid+1;
        }
      }
      return ans;
    }
}