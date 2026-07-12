class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        if (n == 0) return new int[0];
        int[][] nums = new int[arr.length][2];
        for(int i=0;i<arr.length;i++){
            nums[i][0] = arr[i];
            nums[i][1] = i;
        }
        Arrays.sort(nums, (a, b) -> Integer.compare(a[0], b[0]));
        int[] ans = new int[n];
        int rank=1;
        ans[nums[0][1]] = rank;
        for (int i = 1; i < n; i++) {
            if (nums[i][0] != nums[i-1][0]) {
                rank++;
            }
            ans[nums[i][1]]=rank;
        }
        return ans;
    }
}