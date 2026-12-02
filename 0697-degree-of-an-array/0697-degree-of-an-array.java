class Solution {
    public int findShortestSubArray(int[] nums) {
        HashMap<Integer,Integer> st=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(st.containsKey(nums[i])){
                st.put(nums[i],st.get(nums[i])+1);
                continue;
            }
            st.put(nums[i],1);
        }
        int max=0;
        int key=0;
        int j=0;
        int count=100000;
        for(int value: st.values()){
            if(value>max){
                max=value;
            }
        }
        int arr[]=new int[max];
        for(Map.Entry <Integer,Integer> entry: st.entrySet()){
            if(entry.getValue()==max){
                key=entry.getKey();
                j=0;
                for(int i=0;i<nums.length;i++){
                    if(nums[i]==key){
                        arr[j]=i;
                        j++;
                    }
                }
                if(count>arr[arr.length-1]-arr[0]+1){
                count=arr[arr.length-1]-arr[0]+1;
            }
            }
        }
        return count;
    }
}