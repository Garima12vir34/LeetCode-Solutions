class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<asteroids.length;i++){
            if(asteroids[i]>0){
                st.push(asteroids[i]);
            }else{
                while(!st.isEmpty()&&st.peek()>0&&st.peek()<-1*asteroids[i]){
                    st.pop();
                }
                if(!st.isEmpty()&&st.peek()>0&&st.peek()>-1*asteroids[i]){
                    continue;
                }
                if(!st.isEmpty()&& st.peek()==-1*asteroids[i]){
                    st.pop();
                    continue;
                }
                if(st.isEmpty()|| st.peek()<0){
                    st.push(asteroids[i]);
                }
            }
        }
        int[] answer = new int[st.size()];
        int i=st.size()-1;
        while(!st.isEmpty()&&i!=-1){
           answer[i]=st.peek();
           st.pop();
           i--;
        }
        return answer;
    }
}