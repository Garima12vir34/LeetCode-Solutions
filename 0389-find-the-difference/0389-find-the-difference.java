class Solution {
    public char findTheDifference(String s, String t) {
        HashMap<Character,Integer> st=new HashMap<>();
        char c=' ';
         for(int i=0;i<s.length();i++){
            if(st.containsKey(s.charAt(i))){
                st.put(s.charAt(i),st.get(s.charAt(i))+1);
                continue;
            }
            st.put(s.charAt(i),1);
         }
         for(int i=0;i<t.length();i++){
            if(st.containsKey(t.charAt(i))){
                st.put(t.charAt(i),st.get(t.charAt(i))-1);
                continue;
            } 
            st.put(t.charAt(i),1);
         }
      for(Map.Entry <Character,Integer> entry:st.entrySet()){
        if(entry.getValue().equals(1)||entry.getValue().equals(-1)){
            c=entry.getKey();
        }
      }
      return c;
    }
}