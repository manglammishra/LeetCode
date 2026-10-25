class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int norot=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2) q.add(new int[]{i,j});
                else if(grid[i][j]==1) norot++;
            }
        }
        int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
        int min=0;
        while(!q.isEmpty() && norot>0){
            int size = q.size();
            for(int i=0;i<size;i++){
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                for(int[] di: dir){
                    int nr = r+di[0];
                    int nc = c+di[1];
                    if(nr>=0 && nr<m && nc>=0 && nc<n && grid[nr][nc]==1){
                        grid[nr][nc]=2;
                        norot--;
                        q.add(new int[]{nr,nc});
                    }
                }
            }
            min++;
        }
        return norot==0?min:-1;
    }
}