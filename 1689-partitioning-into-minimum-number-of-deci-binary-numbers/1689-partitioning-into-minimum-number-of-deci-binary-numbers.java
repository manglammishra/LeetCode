class Solution {
    public int minPartitions(String n) {
        int s = n.length();
        int max=0;
        for(int i=0;i<s;i++){
            int dg=n.charAt(i)-'0';
            if(dg>max) max=dg;
        }
        return max;
    }
}