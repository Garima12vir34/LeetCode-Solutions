class Solution {
    public boolean days(int[] nums,int days, int mid){
     long total=0;
     for(int i=0;i<nums.length;i++){
      if(nums[i]>mid){
         return false;
        }
       total+=nums[i];
       if(total>mid){
        days--;
        total=nums[i];
       }
       if(total==mid){
        total=0;
        days--;
       }
     }
     if(total>0){
        days--;
     }
     if(days>=0){
        return true;
     }
     return false;
    }
    public int shipWithinDays(int[] weights, int days) {
        int high=0;
        int low=weights[0];
        for(int i=0;i<weights.length;i++){
            if(weights[i]<low){
                low=weights[i];
            }
            high+=weights[i];
        }
        int ans=0;
        while(low<=high){
         int mid=low+(high-low)/2;
         if(days(weights,days,mid)){
            high=mid-1;
            ans=mid;
         }else{
            low=mid+1;
         }
        }
        return ans;
    }
}