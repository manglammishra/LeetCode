class Solution {
    public int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
        int sm = 1;
        for (int num:nums) {
            if (num == sm) sm++;
        }
        return sm;
    }
}