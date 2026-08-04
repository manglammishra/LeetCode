class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> adj) {
        int n= adj.size();
        boolean[] visited = new boolean[n];
        visited[0] = true;
        bfs(0,adj,visited);
        for(boolean ele:visited){
            if(ele==false) return false;
        }
        return true;
    }
    public void bfs(int i, List<List<Integer>> adj, boolean[] visited){
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while(q.size()>0){
            int front = q.remove();
            for(int ele: adj.get(front)) // us puri list me hame us index(front) ki list chahiye
            if(!visited[ele]){
                visited[ele] = true;
                q.add(ele);
            }
        }
    }
}