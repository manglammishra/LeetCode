class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n+1];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }
        return lis(0,-1,nums,dp);
    }
    public int lis(int i,int j,int[] nums,int[][] dp){
        if(i==nums.length) return 0;
        if(dp[i][j+1]!=-1) return dp[i][j+1];
        int skip = lis(i+1,j,nums,dp);
        int pick = 0;
        if(j==-1|| nums[i]>nums[j]) pick = 1+ lis(i+1,i,nums,dp);
        return dp[i][j+1] = Math.max(pick,skip);
    }
}