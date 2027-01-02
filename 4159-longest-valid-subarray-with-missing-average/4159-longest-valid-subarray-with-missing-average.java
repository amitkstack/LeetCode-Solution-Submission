class Solution {
    public int longestValidSubarray(int[] nums) {
        int n = nums.length;
        int maxLen = 0;
        Set<Long> seen = new HashSet<>();
        for(int i=0; i<n; i++){
            if(n-i <= maxLen) break;
            seen.clear();
            long sum = 0;
            for (int j=i; j<n; j++) {
                sum += nums[j];
                seen.add((long) nums[j]);
                int len = j-i+1;
                if(len <= maxLen || len == 1) continue;
                if(sum % len == 0) {
                    long avg = sum / len;
                    if(!seen.contains(avg)) {
                        maxLen = len;
                    }
                }
            }
        }
        return maxLen;
    }
}
