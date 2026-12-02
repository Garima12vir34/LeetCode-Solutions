class Solution {
    public int maxArea(int[] height) {
      int l=0;
      int r=height.length-1;
      int maxwater=0;
      int area=0;
      while(l<r){
         area=Math.min(height[l],height[r])*(r-l);
         maxwater=Math.max(maxwater,area);
         if(height[l]>height[r]){
            r--;
         }else{
            l++;
         }

      } 
      return maxwater;

    }
}