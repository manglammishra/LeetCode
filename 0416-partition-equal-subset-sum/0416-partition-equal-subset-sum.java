class Solution {
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i:nums) sum+= i;
        if(sum%2!=0) return false;
        int target = sum/2;
        int[][] dp = new int[n][target+1];
        for(int i=0;i<dp.length;i++)
            for(int j=0;j<dp[0].length;j++) dp[i][j]=-1;
        return subset(0,nums,target,dp);
    }
    public boolean subset(int i,int[] nums,int target,int[][] dp){
        if(i==nums.length){
            if(target==0) return true;
            else return false;
        }
        boolean ans=false;
        boolean skip=subset(i+1,nums,target,dp);
        if(dp[i][target]!=-1) return (dp[i][target]==1);
        if(target-nums[i]<0) return skip;
        else{
            boolean pick=subset(i+1,nums,target-nums[i],dp);
            ans= pick || skip;
        }
        if(ans)dp[i][target]=1;
        else dp[i][target]=0;
        return ans;
    }
}