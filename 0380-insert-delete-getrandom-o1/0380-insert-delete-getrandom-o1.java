class RandomizedSet {
      HashSet<Integer> st=new HashSet<>();
      ArrayList<Integer> ss=new ArrayList<>(); 
    public RandomizedSet() {
        
    }
    
    public boolean insert(int val) {
        
        if(st.contains(val)){
            return false;
        }
        st.add(val);
        ss.add(val);
        return true;
    }
    
    public boolean remove(int val) {
        if(st.contains(val)){
            st.remove(val);
            ss.remove(Integer.valueOf(val));
            return true;
        }
        return false;
    }
    
    public int getRandom() {
        Random rand =new Random();
        int index=rand.nextInt(ss.size());
        return ss.get(index);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */