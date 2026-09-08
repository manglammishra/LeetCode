class Solution {
    int[][] dp;
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        dp = new int[n+1][m+1];
        for (int i=0;i<n;i++){
            for(int j=0;j<m;j++){
            dp[i][j] =-1;
            }
        }
        return choose(0,0,s,t);
    }
    public int choose(int i, int j, String s, String t) {
        if (j == t.length()) return 1;
        if (i == s.length()) return 0;
        if (dp[i][j] != -1) return dp[i][j];
        int ans;
        if (s.charAt(i) == t.charAt(j)) {
            int pick = choose(i + 1, j + 1, s, t);
            int skip = choose(i + 1, j, s, t);
            ans = pick + skip;
        }
        else ans = choose(i + 1, j, s, t);
        return dp[i][j] = ans;
    }
}