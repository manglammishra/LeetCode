class Solution {
    // int[] dp;
    // public int numSquares(int n) {
    //     dp= new int[n+1];
    //     Arrays.fill(dp,-1);
    //     return solve(n);
    // }                           MEMOIZATION
    // public int solve(int n) {
    //     if (n==0) return 0;
    //     int ans = Integer.MAX_VALUE;
    //     if(dp[n]!=-1) return dp[n];
    //     for (int i =1;i*i<= n;i++) {
    //         ans = Math.min(ans, 1+solve(n - i*i));
    //     }
    //     dp[n]=ans;
    //     return dp[n];
    // }
    public int numSquares(int n){
        int[] dp=new int[n+1];
        dp[0]=0;                        //TABULATION
        for(int i=1;i<=n;i++){
            dp[i]=Integer.MAX_VALUE;
            for(int j=1;j*j<=i;j++){
                dp[i]=Math.min(dp[i],1+dp[i-j*j]);
            }
        }
        return dp[n];
    }
}