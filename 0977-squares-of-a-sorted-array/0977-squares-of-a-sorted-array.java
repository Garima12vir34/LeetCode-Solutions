class Solution {
    public int[] sortedSquares(int[] nums) {
        for(int i=0;i<nums.length;i++){
           int temp=nums[i]*nums[i];
           int j=i-1;
           nums[i]=temp;
           int l=i;
          while( j>=0 && nums[l]<nums[j]){
             int x=nums[l];
             nums[l]=nums[j];
             nums[j]=x;
             j--;
             l--;
          }
        }
        return nums;
    }
}