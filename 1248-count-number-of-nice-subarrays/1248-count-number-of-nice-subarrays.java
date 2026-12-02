class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int numsArray[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                numsArray[i]=0;
                continue;
            }
            numsArray[i]=1;
        }
        int r=0;
        int l=0;
        int sum=0;
        int count=0;
        while(r<numsArray.length){
            sum+=numsArray[r];
            while(sum>k){
                sum-=numsArray[l];
                l++;
            }
            if(sum<=k){
                count+=(r-l+1);
            }
            r++;
        }
        if(k==0) return count;
         int right=0;
        int left=0;
        int sum1=0;
        int count1=0;
        while(right<numsArray.length){
            sum1+=numsArray[right];
            while(sum1>k-1){
                sum1-=numsArray[left];
                left++;
            }
            if(sum1<=k){
                count1+=(right-left+1);
            }
            right++;
        }
        return count-count1;
    }
}