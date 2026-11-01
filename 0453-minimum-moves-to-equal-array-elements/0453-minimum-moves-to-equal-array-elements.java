class Solution {
    public int minMoves(int[] nums) {
        int min =nums[0];
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(min>nums[i]) min=nums[i];
        }
        int sum=0;
        for(int i=0;i<n;i++) sum+=nums[i];
        return sum-(n*min);
    }
}