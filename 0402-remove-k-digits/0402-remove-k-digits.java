class Solution {
    public String removeKdigits(String num, int k) {
        Stack<String> st=new Stack<>();
        int count=k;
        String s="";
        for(int i=0;i<num.length();i++){
            while(!st.isEmpty()&& Integer.parseInt(st.peek())>Integer.parseInt(String.valueOf(num.charAt(i))) && count > 0){
                st.pop();
                count--;
            }
            st.push(String.valueOf(num.charAt(i)));
        }
        while(count > 0 && !st.isEmpty()){
         st.pop();
          count--;
         }
        while(!st.isEmpty()){
          s=st.peek()+s;
          st.pop();
        }
        StringBuilder sb=new StringBuilder(s);
        while(sb.length()>0 && sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }
        if(sb.length()==0){
            return "0";
        }
        return sb.toString();
    }
}