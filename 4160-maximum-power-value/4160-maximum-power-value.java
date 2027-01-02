class Solution {
    private static final long MOD = 1_000_000_007L;
    public int maximumPowerValue(int n) {
        if(n <= 2) return 1;
        if(n == 3) return 2;
        if(n == 4) return 4;
        if(n == 5) return 9;
        double lo = 1.0, hi = n;
        for(int i=0; i<60; i++) {
            double mid = lo + (hi-lo)/2.0;
            if(mid * (Math.log(mid) + 1.0) < n) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
        long x1 = (long) Math.floor(lo);
        long x2 = x1 + 1;
        double val1 = (n - x1) * Math.log(x1);
        double val2 = (n - x2) * Math.log(x2);
        long bestX = (val2 > val1) ? x2 : x1;
        return (int) modPow(bestX, n-bestX, MOD);
    } 
    private long modPow(long base, long exp, long mod) {
        long res = 1;
        base %= mod;
        while(exp > 0) {
            if((exp & 1) == 1) {
                res = (res * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}
