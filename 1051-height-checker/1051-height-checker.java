class Solution {
    public int heightChecker(int[] heights) {
        int n=heights.length;
        int expected[]= new int[n];
        for(int i=0;i<n;i++){
            expected[i]=heights[i];
        }
        for(int i=0;i<n-1;i++){
            int flag=0;
            for(int j=0;j<n-i-1;j++){
                if(expected[j]>expected[j+1]){
                    int temp=expected[j];
                    expected[j]=expected[j+1];
                    expected[j+1]=temp;
                    flag=1;
                }
            }
            if(flag!=1){
                break;
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            if(expected[i]!=heights[i]){
                count++;
            }
        }
        return count;
    }
}