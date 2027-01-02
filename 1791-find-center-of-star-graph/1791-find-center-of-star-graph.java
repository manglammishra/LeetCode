class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        int m=edges[0].length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                map.put(edges[i][j],map.getOrDefault(edges[i][j],0)+1);
            }
        }
        for (int key:map.keySet()){
            if (map.get(key)==n) return key;
        }
        return -1;
    }
}