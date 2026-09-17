class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max=0;
        for(int pile:piles) max= Math.max(max,pile);
        int n= piles.length;
        int s=1, e=max, ans=max;
        while(s<=e){
            long hours = 0;
            int mid = s+(e-s)/2;
            for(int pile:piles) hours+=(pile+mid-1)/mid;
            if(hours<=h){
                ans=mid;
                e=mid-1;
            }
            else s=mid+1;
        }
        return ans;
    }
}