class Solution {
    public int totalFruit(int[] fruits) {
    int maxlength=0;
    int l=0;
    int r=0;
    HashMap<Integer,Integer> map =new HashMap<>();
    while(r<fruits.length){
        if(map.containsKey(fruits[r])){
            map.put(fruits[r],map.get(fruits[r])+1);
        }else{
            map.put(fruits[r],1);
        }
        while(map.size()>2){
           map.put(fruits[l],map.get(fruits[l])-1);
           if(map.get(fruits[l])==0){
            map.remove(fruits[l]);
           }
           l++;
        }
        maxlength=Math.max(maxlength,r-l+1);
        r++;
    }
    return maxlength;
    }
}