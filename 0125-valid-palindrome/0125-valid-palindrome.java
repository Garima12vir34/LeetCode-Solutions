class Solution {
    public boolean isPalindrome(String s) {
        String r=s.toLowerCase();
        String result="";
        for(int i=0;i<r.length();i++){
            if(Character.isLetterOrDigit(r.charAt(i))){
              result= result+(r.charAt(i));
            }
        }
        int j=result.length()-1;
        for(int i=0;i<result.length()/2;i++){
            if(result.charAt(i)==(result.charAt(j))){
                j--;
                continue;
                
            } if(result.charAt(i)!=(result.charAt(j))){
                return false;
            }
        }
        return true;
    }
}