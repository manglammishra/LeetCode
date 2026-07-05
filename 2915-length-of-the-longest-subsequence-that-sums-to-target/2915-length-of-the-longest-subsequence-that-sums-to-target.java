// class Solution {
//     public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
//         int[][] dp= new int[nums.size()][target+1];
//         for(int i=0;i<dp.length;i++){
//             for(int j=0;j<dp[0].length;j++){
//                 dp[i][j]=-1;
//             }
//         }
//         return subset(0,nums,target,dp);
//     }
//     public int subset(int i,List<Integer> nums, int target,int[][] dp){
//         if(target==0) return 0;
//         if(i==nums.size()) return -1;
//         if(dp[i][target]!=-1) return dp[i][target];
//         int skip = subset(i+1,nums,target,dp);
//         if(target-nums.get(i)<0) return skip;
//         int re = subset(i+1,nums,target-nums.get(i),dp);
//         int pick=-1;
//         if(re!=-1) pick=1+re;
//         return dp[i][target]= Math.max(pick,skip);
//     }
// }
class Solution {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int[] dp = new int[target + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int num : nums) {
            for (int sum = target; sum>=num;sum--) {
                if (dp[sum-num]!=-1) {
                    dp[sum] = Math.max(dp[sum],1+dp[sum-num]);
                }
            }
        }
        return dp[target];
    }
}