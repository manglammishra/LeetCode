class Solution {
    public int climbStairs(int n, int[] costs) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return moves(0,costs,n,dp);
    }
    public int moves(int i,int[] costs,int n,int[] dp){
        if(i==n) return 0;
        if(dp[i] !=-1) return dp[i];
        int ans=Integer.MAX_VALUE;
        for(int j=1;j<=3;j++){
            if(i+j<=n){
                int cost = costs[i+j-1]+j*j;
                int rem = moves(i+j,costs,n,dp);
                ans = Math.min(ans,cost+rem);
            }
        }
        return dp[i]=ans;
    }
}