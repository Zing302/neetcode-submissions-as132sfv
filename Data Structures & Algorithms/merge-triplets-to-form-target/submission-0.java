class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] vals = new boolean[3];
        for(int i = 0; i < triplets.length; i++){
            int[] triple = triplets[i];
            vals[0] |= (target[0] == triple[0] && triple[1] <= target[1] && triple[2] <= target[2]);
            vals[1] |= (target[1] == triple[1] && triple[0] <= target[0] && triple[2] <= target[2]);
            vals[2] |= (target[2] == triple[2] && triple[1] <= target[1] && triple[0] <= target[0]);
        }
        for(boolean pos:vals){
            if(pos == false){
                return false;
            }
        }
        return true;

    }
}
