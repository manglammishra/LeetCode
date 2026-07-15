class Solution {
    public int maxArea(int[] height) {
        int n= height.length;
        int maxwater=0;
        int lp=0,rp=n-1;
        while(lp<rp){
            int wt = rp-lp;
            int ht= Math.min(height[lp],height[rp]);
            int curr= wt*ht;
            maxwater=Math.max(maxwater,curr);
            if (height[lp] < height[rp]) lp++;
            else rp--;
        }
        return maxwater;
    }
}