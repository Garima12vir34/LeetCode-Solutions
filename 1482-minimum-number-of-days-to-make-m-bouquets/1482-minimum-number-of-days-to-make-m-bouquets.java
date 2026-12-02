class Solution {
    public boolean bouquets(int[] arr,int mid,int k,int m){
        int count=0;
        int bouq=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=mid){
                count++;
                if(count==k){
                    bouq++;
                    count=0;
                }
            }else{
                count=0;
            }
        }
        if(bouq>=m){
            return true;
        }
        return false;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        if(bloomDay.length<(long)m*k){
            return -1;
        }
        int max=bloomDay[0];
        int min=bloomDay[0];
        for(int i=0;i<bloomDay.length;i++){
        if(bloomDay[i]>max){
            max=bloomDay[i];
        }
        if(bloomDay[i]<min){
            min=bloomDay[i];
        }
        }
        if(min==max){
            return min;
        }
        int ans=0;
        while(min<=max){
            int mid=min+(max-min)/2;
             if(bouquets(bloomDay,mid,k,m)){
                max=mid-1;
                ans=mid;
             }else{
                min=mid+1;
             }
        }
       return ans;  
    }
}