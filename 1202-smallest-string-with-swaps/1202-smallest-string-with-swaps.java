class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int[] parent = new int[n];
        int[] size = new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
        for(List<Integer> pair:pairs){
            union(pair.get(0),pair.get(1),parent,size);
        }
        Map<Integer, PriorityQueue<Character>> q = new HashMap<>();
        for(int i=0;i<n;i++){
            int root = find(i,parent);
            q.computeIfAbsent(root,key -> new PriorityQueue<>()).offer(s.charAt(i));
        }
        StringBuilder ans = new StringBuilder(n);
        for (int i=0;i<n;i++) {
            int root = find(i,parent);
            ans.append(q.get(root).poll());
        }
    return ans.toString();
    }
    public int find(int node,int[] parent){
        if(node!=parent[node]){
            parent[node]=find(parent[node],parent);
        }
        return parent[node];
    }
    public void union(int a,int b,int[] parent,int[] size){
        int rA=find(a,parent);
        int rB=find(b,parent);
        if(rA==rB) return;
        if(size[rA]<size[rB]){
            int temp = rA;
            rA=rB;
            rB=temp;
        }
        parent[rB] = rA;
        size[rA] += size[rB];
    }
}