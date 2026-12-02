class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer> st=new HashMap<>();
        for(int i=0;i<magazine.length();i++){
            if(st.containsKey(magazine.charAt(i))){
                st.put(magazine.charAt(i),st.get(magazine.charAt(i))+1);
                continue;
            }
            st.put(magazine.charAt(i),1);
        }
        for(int i=0;i<ransomNote.length();i++){
            if(st.containsKey(ransomNote.charAt(i))){
                st.put(ransomNote.charAt(i),st.get(ransomNote.charAt(i))-1);
            }else{
                return false;
            }
        }
        for(Map.Entry <Character,Integer> entry:st.entrySet()){
            if(entry.getValue()<0){
                return false;
            }
        }
        return true;
    }
}