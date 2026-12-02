class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        if(nums[0]!=nums[1]){
            return nums[0];
        }
        if(nums[n-1]!=nums[n-2]){
            return nums[n-1];
        }
        int low=1;
        int high= n-2;
        while(low<=high){
           int mid=(low+high)/2;
           if(nums[mid-1]!=nums[mid] && nums[mid+1]!=nums[mid]){
            return nums[mid];
           } 
           if(nums[mid-1]==nums[mid]){
            if(mid%2==0){
                high=mid-1;
                continue;
            }else{
               low=mid+1;
               continue;
            }
           }
           if(nums[mid+1]==nums[mid]){
              if(mid%2==0){
                low=mid+1;
                continue;
              }else{
                high=mid-1;
                continue;
              }
           }
        }
        return -1;
    }
}