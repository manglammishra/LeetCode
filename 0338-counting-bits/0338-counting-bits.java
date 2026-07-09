class Solution {
    public int[] countBits(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        dp[0] = 0;
        for (int i=0;i<=n;i++) {
            dp[i] = count(i,dp);
        }
        return dp;
    }
    public int count(int i,int[] dp){
        if(i==0) return 0;
        if(dp[i]!=-1) return dp[i];
        return dp[i] = count(i/2,dp)+(i%2);
    }
}