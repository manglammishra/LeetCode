class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int[] min = new int[nums.length];
        min[nums.length-1] = nums[nums.length-1];
        for (int i=nums.length-2;i>=0;i--) {
            min[i] = Math.min(nums[i], min[i+1]);
        }
        int max = Integer.MIN_VALUE;
        for (int i=0;i<nums.length;i++) {
            max = Math.max(max, nums[i]);
            int diff = max - min[i];
            if (diff <= k) {
                return i;
            }
        }
        return -1;
    }
}