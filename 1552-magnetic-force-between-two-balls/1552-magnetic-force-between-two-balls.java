class Solution {
    public  boolean CanWePlaceMagnets(int[] arr, int m,int mid){
      int prev=0;
      int next=0;
      m--;
      for(int i=1;i<arr.length;i++){
        next=i;
        if((arr[next]-arr[prev])>=mid){
            m--;
            prev=i;
        }
        if(m==0){
            return true;
        }
      }
      return false;
    }
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int high=position[position.length-1]-position[0];
        if(m==2){
            return high;
        }
        int low=1;
        int ans=0;
        while(low<=high){
          int mid=(low+high)/2; 
          if(CanWePlaceMagnets(position,m,mid)){
            low=mid+1;
            ans=Math.max(ans,mid);
          }else{
            high=mid-1;
          }
        }
        return ans;
    }
}