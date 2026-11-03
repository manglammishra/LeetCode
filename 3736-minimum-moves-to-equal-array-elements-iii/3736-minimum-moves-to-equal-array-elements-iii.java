class Solution {
    public int minMoves(int[] nums) {
        int max =nums[0];
        int n=nums.length;
        int sum=0;
        for(int i=0;i<n;i++){
            max= Math.max(max,nums[i]);
            sum+=nums[i];
        } 
        return (max*n)-sum;
    }
}