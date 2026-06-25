class Solution {
    // public int uniquePaths(int m, int n) {
    //     int[][] dp= new int[m][n];
    //     for(int i=0;i<m;i++){
    //         for(int j=0;j<n;j++){
    //             dp[i][j]=-1;
    //         }
    //     }
    //     return paths(0,0,m,n,dp);
    // }
    // public int paths(int row,int cols,int m,int n,int[][] dp){
    //     if(row>=m || cols>=n) return 0;
    //     if(row==m-1 && cols==n-1) return 1;
    //     if(dp[row][cols]!=-1) return dp[row][cols];
    //     int right=paths(row,cols+1,m,n,dp);
    //     int down=paths(row+1,cols,m,n,dp);
    //     return dp[row][cols]= right+down;
    // }
    public int uniquePaths(int m, int n){ // TABULATION
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0||j==0) dp[i][j]=1;
                else dp[i][j]=dp[i][j-1]+dp[i-1][j];
            }
        }
        return dp[m-1][n-1];
    }
}