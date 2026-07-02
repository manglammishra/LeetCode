class Solution {
    public int matchPlayersAndTrainers(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i=0,j=0;
        while(g.length>i && s.length>j){
            if(s[j]>=g[i]) i++;
            j++;
        }
        return i;
    }
}