class Solution {
    public int numberOfSubstrings(String s) {
        int maxsub=0;
        int l=0;
        int r=0;
        HashMap<Character,Integer> map=new HashMap<>();
       while(r<s.length()){
        if(map.containsKey(s.charAt(r))){
            map.put(s.charAt(r),map.get(s.charAt(r))+1);
        }else{
            map.put(s.charAt(r),1);
        }
        while(map.size()==3){
            maxsub+=s.length()-r;
            map.put(s.charAt(l),map.get(s.charAt(l))-1);
            if(map.get(s.charAt(l))==0){
                map.remove(s.charAt(l));
            }
            l++;
        }
        r++;
       }
       return maxsub;
    
}}