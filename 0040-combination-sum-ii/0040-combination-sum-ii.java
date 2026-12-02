class Solution {
    public void combsum(int indx, int target,int[] candidates,List<Integer> st,List<List<Integer>> mn){
            if(target==0){
                mn.add(new ArrayList<>(st));
                 return;
            }
        for(int i=indx;i<candidates.length;i++){
        if(i>indx && candidates[i]==candidates[i-1]) continue;
        if(candidates[i]>target)break;
        st.add(candidates[i]);
        combsum(i+1,target-candidates[i],candidates,st,mn);
        st.remove(Integer.valueOf(candidates[i]));}
        }
    
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> mn=new ArrayList<>();
        Arrays.sort(candidates);
        combsum(0,target,candidates,new ArrayList<>(),mn);
        return mn;
    }
}