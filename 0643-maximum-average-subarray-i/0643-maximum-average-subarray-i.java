class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum=0;
        double maxsum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        maxsum=sum;
        int l=0;
        int r=k-1;
        while(r!=nums.length-1){
           sum=sum-nums[l];
           l++;
           r++;
           sum=sum+nums[r];
           maxsum=Math.max(maxsum,sum);
        }
        return maxsum/k;
    }
}