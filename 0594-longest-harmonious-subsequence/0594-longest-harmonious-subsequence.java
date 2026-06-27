class Solution {
    public int findLHS(int[] nums) {
        int n = nums.length;
        int max = 0;
        for (int i = 0; i < n; i++) {
            int len = 0;
            boolean hasNeighbor = false;
            for (int j = 0; j < n; j++) {
                if (nums[j] == nums[i])
                    len++;
                else if (nums[j] == nums[i] + 1) {
                    len++;
                    hasNeighbor = true;
                }
            }
            if (hasNeighbor)
                max = Math.max(max, len);
        }
        return max;
    }
}