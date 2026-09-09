class Solution {
    public long countCommas(long n) {
        long cnt=0;
        long base=1000;
        while (n>=base) {
            cnt += (n-base+1);
            if (base> Long.MAX_VALUE / 1000) break;
            base *= 1000;
        }
        return cnt;
    }
}