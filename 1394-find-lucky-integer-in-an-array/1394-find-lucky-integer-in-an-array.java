class Solution {
    public int findLucky(int[] arr) {
        HashMap <Integer,Integer> st=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(st.containsKey(arr[i])){
                st.put(arr[i],st.get(arr[i])+1);
                continue;
            }
            st.put(arr[i],1);
        }
        int count=0;
        for(Map.Entry <Integer,Integer> entry:st.entrySet()){
            if(entry.getValue().equals(entry.getKey())){
                count=entry.getKey();
            }
               }
            if(count==0){
                count=-1;
            }
        return count;
    }
}