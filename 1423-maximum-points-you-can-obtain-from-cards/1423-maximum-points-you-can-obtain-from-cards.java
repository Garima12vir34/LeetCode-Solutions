class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int lsum=0;
        int rsum=0;
        int maxsum=0;
        int l=k-1;
        int r=cardPoints.length-1;
        for(int i=0;i<k;i++){
            lsum=lsum+cardPoints[i];
        }
        maxsum=lsum;
        while(l!=-1){
            lsum=lsum-cardPoints[l--];
            rsum=rsum+cardPoints[r--];
            maxsum=Math.max(maxsum,lsum+rsum);
        }
        return maxsum;
    }
}