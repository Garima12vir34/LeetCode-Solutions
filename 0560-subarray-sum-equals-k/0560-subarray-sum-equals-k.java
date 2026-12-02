class Solution {
    public int subarraySum(int[] nums, int k) {
     HashMap<Integer,Integer> st=new HashMap<>();
     int prefix=0;
     int count=0;
     st.put(0,1);
     for(int i=0;i<nums.length;i++){
        prefix+=nums[i];
           int need =prefix-k;
           if(st.containsKey(need)){
            count+=st.get(need);
           }
           if(st.containsKey(prefix)){
            st.put(prefix,st.get(prefix)+1);
            continue;
           }
           st.put(prefix,1);
        }
        return count;
    }
}