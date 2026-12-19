class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n= nums.length;
        long lsum=0;
        long minD = Integer.MAX_VALUE;
        int ans=0;
        long totalsum=0;
        for(int i=0;i<n;i++){
            totalsum+=nums[i];
        }
        for(int i=0;i<n;i++){
            lsum+=nums[i];
            long rsum=totalsum-lsum;
            long lavg=lsum/(i+1);
            long ravg=0;
            if(i!=n-1) ravg = rsum/(n-i-1);
            long diff = Math.abs(lavg-ravg);
            if(diff<minD){
                minD=diff;
                ans=i;
            }
        }
        return ans;
    }
}