class Solution {
    public boolean isHappy(int n) {
        Set<Integer> visited = new HashSet<>();
        while(!visited.contains(n)){
            visited.add(n);
            n = square(n);
            if(n == 1){
                return true;
            }
        }
        return false;
    }

    private int square(int n){
        int res = 0;
        while(n > 0){
            int dight = n%10;
            res += dight*dight;
            n/=10;
        }
        return res;
    }
}
