class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character,String> st=new HashMap<>();
        HashMap<String,Character> ss=new HashMap<>();
        String[] words=s.split(" ");
        if(pattern.length()!=words.length) return false;
        for(int i=0;i<pattern.length();i++){
            if(st.containsKey(pattern.charAt(i))){
                if(!st.get(pattern.charAt(i)).equals(words[i])){
                    return false;
                }}
                st.put(pattern.charAt(i),words[i]);
            }
        
        for(int i=0;i<pattern.length();i++){
            if(ss.containsKey(words[i])){
                if(ss.get(words[i])!=pattern.charAt(i)){
                    return false;
                }}
                ss.put(words[i],pattern.charAt(i));
            }
        
        return true;
    }
}