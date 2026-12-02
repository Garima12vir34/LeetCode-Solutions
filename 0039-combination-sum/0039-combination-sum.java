
class Solution {
    public void sumcomb(int indx,int sum,int[] candidates,List<Integer> ty,List<List<Integer>> st){
            if(indx==candidates.length){
                if(sum==0){
                   st.add(new ArrayList<>(ty));
                }
                return;
            }
            if(sum>=candidates[indx]){
            ty.add(candidates[indx]);
            sumcomb(indx,sum-candidates[indx],candidates,ty,st);
            ty.remove(Integer.valueOf(candidates[indx]));}
            sumcomb(indx+1,sum,candidates,ty,st);
        }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> st=new ArrayList<>();
        sumcomb(0,target,candidates,new ArrayList<>(),st);
        return st;
    }
}