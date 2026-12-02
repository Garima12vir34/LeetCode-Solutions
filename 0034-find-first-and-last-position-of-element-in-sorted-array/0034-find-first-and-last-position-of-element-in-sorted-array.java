class Solution {
    public int lowerbound(int[] arr,int target){
        int high=arr.length-1;
        int low=0;
        int ans=-1;
        while(low<=high){
          int mid=(low+high)/2;
          if(arr[mid]==target){
            ans=mid;
            high=mid-1;
          }else if(arr[mid]>target){
            high=mid-1;
          }else{
            low=mid+1;
          }
        }
        return ans;
    }
    public int upperbound(int[] arr,int target){
        int high=arr.length-1;
        int low=0;
        int ans=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==target){
                ans=mid;
                low=mid+1;
            }else if(arr[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
       int arr[]=new int[2];
       arr[0]=lowerbound(nums,target);
       arr[1]=upperbound(nums,target);
       return arr;
    }
}