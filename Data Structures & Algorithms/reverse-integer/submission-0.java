class Solution {
    public int reverse(int x) {
        long res = reverse(x,0);
        if(res < Integer.MIN_VALUE || res > Integer.MAX_VALUE){
            return 0;
        }
        return (int)res;
    }

    private long reverse(int x,long res){
        if(x == 0){
            return res;
        }
        long dight = x % 10;
        res = res*10 + dight;
        return reverse(x/10, res);
    }
}
