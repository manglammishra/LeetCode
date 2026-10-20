class Solution {
    public int maxSum(List<Integer> nums, int k) {
        long MOD = 1000000007L;
        int[] cnt = new int[31];
        for(int num:nums){
            for(int j=0;j<31;j++){
                if((num & (1<<j))!=0) cnt[j]++;
            }
        }
        long ans =0;
        for(int i=0;i<k;i++){
            long num=0;
            for (int j=0;j<31;j++){
                if (cnt[j]>0){
                    num |= (1L << j);
                    cnt[j]--;
                }
            }
            ans=(ans+num*num%MOD) % MOD;
        }
        return (int)ans;
    }
}