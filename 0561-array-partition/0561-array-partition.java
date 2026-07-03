class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int sum=0;
        for(int i=0;i<nums.length;i+=2){
            sum+=nums[i];
        }
        return sum;
    }
    // if (i >= nums.length) return 0;         Thinking for recursion
    //     int min = Math.min(nums[i], nums[i + 1]);
    //     return pairMin + solve(nums,i+2);
}