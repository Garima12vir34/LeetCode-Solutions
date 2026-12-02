class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> map=new HashMap<>();
        int l=0;
        int r=0;
        int count=0;
        int minlen=Integer.MAX_VALUE;
        int stindex=-1;
        for(int i=0;i<t.length();i++){
            if(map.containsKey(t.charAt(i))){
                map.put(t.charAt(i),map.get(t.charAt(i))+1);
            }else{
                map.put(t.charAt(i),1);
            }
        }
        while(r<s.length()){
            if(map.containsKey(s.charAt(r))){
                if(map.get(s.charAt(r))>0){
                    count++;
                }
                map.put(s.charAt(r),map.get(s.charAt(r))-1);
            }else{
                map.put(s.charAt(r),-1);
            }
            while(count==t.length()){
                if((r-l+1)<minlen){
                    minlen=r-l+1;
                    stindex=l;
                }
                if(map.containsKey(s.charAt(l))){
                    map.put(s.charAt(l),map.get(s.charAt(l))+1);
                    if(map.get(s.charAt(l))>0){
                        count--;
                    }
                }
                l++;
            }
            r++;
        }
        if(minlen==Integer.MAX_VALUE){
            return "";
        }
        return s.substring(stindex,stindex+minlen);
    }
}