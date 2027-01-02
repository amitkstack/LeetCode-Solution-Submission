class Solution {
    public int scoresSum(int[] nums) {
        int ts = 0;
        for (int x : nums){
            int freq[] = new int[10];
            while(x>0){
                freq[x%10]++;
                x /= 10;
            }
            for(int d = 1; d <= 9; d++){
                if(freq[d] >= 2){
                    ts += d * freq[d];
                }
            }
        }
        return ts;
    }
}
