class Solution {
    public boolean div(int[] nums,int t,int mid){
     long total=0;
     for(int i=0;i<nums.length;i++){
        double l=nums[i];
        double m=mid;
        total+=Math.ceil(l/m);
     }
     if(total<=t){
        return true;
     }
     return false;
    }
    public int smallestDivisor(int[] nums, int threshold) {
       int min=1;
       int max=nums[0];
       int ans=-1;
       for(int i=0;i<nums.length;i++){
         if(nums[i]>max){
            max=nums[i];
         }
       }
       while(min<=max){
         int mid=min+(max-min)/2;
         if(div(nums,threshold,mid)){
            max=mid-1;
            ans=mid;
         }else{
            min=mid+1;
         }
       }
       return ans; 
    }
}