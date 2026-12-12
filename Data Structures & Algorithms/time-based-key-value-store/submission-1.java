class TimeMap {
    private static class Pair{
        String key;
        int val;
        Pair(String key, int val){
            this.key = key;
            this.val = val;
        }
    }
    private Map<String, List<Pair>> map;
    public TimeMap() {
        this.map = new HashMap<>();
        
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k-> new ArrayList<>()).add(new Pair(value,timestamp));
        
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)) return "";
        List<Pair> list = map.get(key);
        int n = list.size();
        int low = 0; 
        int high= n-1;
        String res = "";
        while(low<=high){
            int mid = low+(high-low)/2;
            if(list.get(mid).val<=timestamp){
                res = list.get(mid).key;
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return res;    
    }
}
