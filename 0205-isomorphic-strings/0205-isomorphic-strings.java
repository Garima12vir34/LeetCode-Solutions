class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> st=new HashMap<>();
        HashMap<Character,Character> ss=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(st.containsKey(s.charAt(i))){
                if(st.get(s.charAt(i)).equals(t.charAt(i))){
                    continue;
                }else{
                    return false;
                }
            }
            st.put(s.charAt(i),t.charAt(i));
        }
           for(int i=0;i<s.length();i++){
            if(ss.containsKey(t.charAt(i))){
                if(ss.get(t.charAt(i)).equals(s.charAt(i))){
                    continue;
                }else{
                    return false;
                }
            }
            ss.put(t.charAt(i),s.charAt(i));
        }
        return true;
    }
}