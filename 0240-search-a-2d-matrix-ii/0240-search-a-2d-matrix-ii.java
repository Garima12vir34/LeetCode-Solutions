class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
       int row=0;
       int col=matrix[0].length-1;
       while(col!=-1 && row!=matrix.length){
        if(matrix[row][col]==target){
            return true;
        }
        if(matrix[row][col]>target){
            col--;
            continue;
        }
        if(matrix[row][col]<target){
            row++;
            continue;
        }
       } 
       return false;
    }
}