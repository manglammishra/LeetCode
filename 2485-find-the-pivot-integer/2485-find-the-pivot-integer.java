class Solution {
    public int pivotInteger(int n) {
        int j = (n*(n+1))/2;
        int m = (int)Math.sqrt(j);
        if(m*m==j) return m;
        return -1;
    }
}