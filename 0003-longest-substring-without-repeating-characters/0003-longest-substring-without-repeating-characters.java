class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxlength=0;
        int l=0;
         for(int i=0;i<s.length();i++){
             l=0;
             HashSet<Character> st=new HashSet<>();
            for(int j=i;j<s.length();j++){
                char ss=s.charAt(j);
                if(st.contains(ss)){
                    break;
                }
                st.add(ss);
                l=l+1;
            }
            maxlength=Math.max(maxlength,l);
         }
         return maxlength;
           }
        }

