class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] freq = new int[26];
        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i) - 'a'] = i;
        }
        int size = 0;
        int end = 0;
        List<Integer> res = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            end = Math.max(freq[s.charAt(i) - 'a'], end);
            size++;
            if(i == end){
                res.add(size);
                size = 0;
            } 
        }
        return res;
    }
}
