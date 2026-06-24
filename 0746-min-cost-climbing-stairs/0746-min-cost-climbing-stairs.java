class Solution {
    static int[] dp;
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        dp=new int[n];
        Arrays.fill(dp,-1);
        return Math.min(jump(cost,0),jump(cost,1));
    }
    public int jump(int[] cost,int i) {
        if(i>=cost.length) return 0;
         if(dp[i]!=-1) return dp[i];
        int first=cost[i]+jump(cost,i+1);
        int sec=cost[i]+jump(cost,i+2);
        int ans=Math.min(first,sec);
        dp[i]=ans;
        return ans;
    }
}