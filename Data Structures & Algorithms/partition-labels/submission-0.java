class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> mp = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            mp.put(s.charAt(i),i);
        }
        int size = 0;
        int end = 0;
        List<Integer> res = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            end = Math.max(mp.get(s.charAt(i)), end);
            size++;
            if(i == end){
                res.add(size);
                size = 0;
            } 
        }
        return res;
    }
}
