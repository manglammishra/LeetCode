class Solution {
    int n,m;
    public int minCost(int[][] grid) {
        n = grid.length;
        m = grid[0].length;
        int[][][] dp = new int[n][m][1024];
        for(int i=0;i<n;i++) {
            for (int j=0;j<m;j++) {
                Arrays.fill(dp[i][j],-1);
            }
        }
        return traverse(0,0,0,grid,dp);
    }
    int traverse(int i, int j, int xor,int[][] grid,int[][][] dp) {
        if(i>=n || j>=m) return Integer.MAX_VALUE;
        xor ^= grid[i][j];
        if(dp[i][j][xor] != -1) return dp[i][j][xor];
        if(i==n-1 && j==m-1) return dp[i][j][xor] = xor;
        int d=traverse(i+1,j,xor,grid,dp);
        int r=traverse(i,j+1,xor,grid,dp);
        return dp[i][j][xor] = Math.min(d,r);
    }
}
