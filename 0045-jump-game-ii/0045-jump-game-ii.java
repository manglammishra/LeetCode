class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int curr = 0;
        int j = 0;
        for (int i = 0; i <nums.length - 1; i++) {
            j = Math.max(j, i+nums[i]);
            if (i==curr){
                jumps++;
                curr = j;
            }
        }
        return jumps;
    }
}