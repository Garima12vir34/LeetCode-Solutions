class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            if(tokens[i].equals("+")||tokens[i].equals("*")||tokens[i].equals("/")||tokens[i].equals("-")){
                int l = Integer.parseInt(st.pop());
                int m = Integer.parseInt(st.pop());
                int k=0;
                if(tokens[i].equals("+")){
                     k=m+l;
                }
                else if(tokens[i].equals("-")){
                     k=m-l;
                }
                else if(tokens[i].equals("*")){
                     k=m*l;
                }
                else if(tokens[i].equals("/")){
                     k=m/l;
                }
                st.push(String.valueOf(k));
            }
            else{
                st.push(tokens[i]);
            }
        }
        int l=Integer.parseInt(st.pop());
        return l;
    }
}