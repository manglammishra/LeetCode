class Solution {
    static int[] dp;
    public int rob(int[] arr) {
        int n=arr.length;
        dp=new int[n];
        Arrays.fill(dp,-1);
        return loot(arr,0);
    }
    public int loot(int[] arr,int i){
        if(i>=arr.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int pick=arr[i]+loot(arr,i+2);
        int skip=loot(arr,i+1);
        int ans =Math.max(pick,skip);
        dp[i]=ans;
        return ans;
    }
}