class Solution {
    // public int maxValidPairSum(int[] nums, int k) {
    //     int[][] dp= new int[nums.length][nums.length];
    //     for (int i=0;i<nums.length; i++) Arrays.fill(dp[i],Integer.MIN_VALUE);
    //     return max(0,1,nums,k,dp);
    // }
    // public int max(int i, int j, int[] nums, int k,int[][] dp) {
    //     if (i==nums.length-1) return Integer.MIN_VALUE;
    //     if (j==nums.length) return max(i+1,i+2,nums,k,dp);
    //     if(dp[i][j]!=-1) return dp[i][j];
    //     int skip = max(i,j+1,nums,k,dp);
    //     int pick = Integer.MIN_VALUE;
    //     if (j-i>=k) pick = nums[i] + nums[j];
    //     return dp[i][j] =Math.max(pick, skip);
    // }
     public int maxValidPairSum(int[] nums, int k){
        int n=nums.length;
        int left = Integer.MIN_VALUE;
        int sum=-1;
        for (int i=k;i<n;i++) {
            left = Math.max(left, nums[i-k]);
            sum = Math.max(sum,left+nums[i]);
        }
        return sum;
     }
 }