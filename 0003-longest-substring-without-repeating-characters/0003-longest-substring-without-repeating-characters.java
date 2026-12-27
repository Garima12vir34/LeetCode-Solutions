class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> arr=new HashMap<>();
        int start=0;
        int i=0;
        int max=0;
        for(i=0;i<s.length();i++){
           if(!arr.containsKey(s.charAt(i))){
            arr.put(s.charAt(i),-1);
           }
           start=Math.max(arr.get(s.charAt(i))+1,start);
           arr.put(s.charAt(i),i);
           max=Math.max(i-start+1,max);
        }
        return max;
    }
}