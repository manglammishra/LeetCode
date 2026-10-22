class Solution {
    public int numEnclaves(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int ans = 0;
        for (int i=1;i<rows-1;i++) {
            for (int j=1;j<cols-1;j++) {
                if (grid[i][j] == 1) {
                    ans+=bfs(grid,i,j);
                }
            }
        }
        return ans;
    }
    public int bfs(int[][] grid,int i,int j){
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i,j});
        grid[i][j]=0;
        int cnt=0;
        boolean touch=false;
        int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
        while(!q.isEmpty()){
            int[] curr= q.poll();
            int r = curr[0];
            int c = curr[1];
            cnt++;
            if(r==0 || r==rows-1 || c==0 || c==cols-1) touch = true;
            for (int[] d:dir) {
            int nr = r + d[0];
            int nc = c + d[1];
            if(nc>=0 && nc<cols && nr>=0 && nr<rows && grid[nr][nc]==1){
                grid[nr][nc]=0;
                q.offer(new int[]{nr,nc});
            }
            }
        }
        return touch?0:cnt;
    }
}