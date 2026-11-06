class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int med=nums[n/2];
        int sd=0;
        for(int i=0;i<n;i++){
            sd+=Math.abs(nums[i]-med);
        }
        return sd;
    }
}