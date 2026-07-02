class Solution {
    public int matchPlayersAndTrainers(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i=0,j=0;
        int cnt=0;
        while(g.length>i && s.length>j){
            if(s[j]>=g[i]){
            cnt++;
            i++;
            j++;
            }
            else j++;
        }
        return cnt;
    }
}