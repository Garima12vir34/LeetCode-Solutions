import java.util.*;
class Solution {
    public int hrseat(int[] piles,int hourly){
        int total=0;
        for(int i=0;i<piles.length;i++){
            double pile=piles[i];
            double hour=hourly;
            double totalhrs=pile/hour;
            total+=Math.ceil(totalhrs);
        }
        return total;
    }
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int high=piles[piles.length-1];
        int low=1;
        int ans=1;
        while(low<=high){
          int mid=(low+high)/2;
          int hrs=hrseat(piles,mid);
          if(hrs>h){
             low=mid+1;
          }else{
            ans=mid;
            high=mid-1;
          }
        }
        return ans;
    }
}