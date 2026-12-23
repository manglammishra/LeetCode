class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;
        Queue<int[]> q = new LinkedList<>();
        boolean[][] vis = new boolean[n][n];
        int[][] dir = {
            {-1,-1},{-1,0},{-1,1},
            {0,-1},{0,1},
            {1,-1}, {1,0},{1,1}
        };
        q.offer(new int[]{0,0});
        vis[0][0]=true;
        int dis=1;
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                int[] curr=q.poll();
                int row = curr[0];
                int col = curr[1];
                if(row==n-1 && col==n-1) return dis;
                for(int[] d:dir){
                    int nr = row+d[0];
                    int nc = col+d[1];
                    if(nr>=0 && nc>=0 &&
                    nr<n && nc<n && grid[nr][nc]==0
                    && !vis[nr][nc]){
                        q.offer(new int[]{nr,nc});
                        vis[nr][nc] = true;
                    }
                }
            }
            dis++;
        }
        return -1;
    }
}