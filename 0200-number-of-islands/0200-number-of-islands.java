class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n= grid[0].length;
        int cnt=0;
        boolean[][] vis = new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
            if(grid[i][j]=='1' && !vis[i][j]){
                bfs(i,j,vis,grid);
                cnt++;
            }
            }
        }
        return cnt;
    }
    public void bfs(int i,int j, boolean[][] vis, char[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{i,j});
        vis[i][j]=true;
        while(!q.isEmpty()){
        int[] front = q.remove();
            int row = front[0];
            int col = front[1];
            if(row-1>=0 && !vis[row-1][col] && grid[row-1][col]=='1'){
                q.add(new int[]{row-1,col});
                vis[row-1][col]=true;
            }
            if(row+1<m && !vis[row+1][col] && grid[row+1][col]=='1'){
                q.add(new int[]{row+1,col});
                vis[row+1][col]=true;
            }
            if(col-1>=0 && !vis[row][col-1] && grid[row][col-1]=='1'){
                q.add(new int[]{row,col-1});
                vis[row][col-1]=true;
            }
            if(col+1<n && !vis[row][col+1] && grid[row][col+1]=='1'){
                q.add(new int[]{row,col+1});
                vis[row][col+1]=true;
            }
        }
    }
}