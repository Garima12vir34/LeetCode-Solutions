class Solution {
    public boolean isPalindrome(int x) {
        int n=x;
        int count=0;
        while(x!=0){
        int temp=x%10;
          count=count*10+temp;
          x=x/10;
        }
        if(n<0){
            return false;
        }
        if(n==count){
            return true;
        }
      return false;
    }
}