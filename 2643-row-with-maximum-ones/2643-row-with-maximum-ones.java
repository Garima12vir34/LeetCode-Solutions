class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
    int m=mat.length; int n=mat[0].length;
    int indx=-1;
    int max=-1;
   for(int i=0;i<m;i++){
      int count=0;
    for(int j=0;j<n;j++){
      if(mat[i][j]==1){
        count++;
        }
    }
    if(count>max){
        max=count;
        indx=i;
    }
   }
   int arr[]={indx,max};
   return arr;
 }
}