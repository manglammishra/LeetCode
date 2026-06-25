class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        int[][] dp= new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }
        return paths(0,0,m,n,obstacleGrid,dp);
    }
    public int paths(int row,int cols,int m,int n,int[][] grid,int[][] dp){
        if(row>=m || cols>=n) return 0;
        if(grid[row][cols]==1) return 0;
        if(row==m-1 && cols==n-1) return 1;
        if(dp[row][cols]!=-1) return dp[row][cols];
        int right=paths(row,cols+1,m,n,grid,dp);
        int down=paths(row+1,cols,m,n,grid,dp);
        return dp[row][cols]= right+down;
    }
}