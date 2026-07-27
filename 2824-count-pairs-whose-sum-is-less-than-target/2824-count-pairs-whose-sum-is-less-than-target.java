class Solution {
    public int countPairs(List<Integer> nums, int target) {
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {
                if (nums.get(i) + nums.get(j) < target) {
                    list.add(Arrays.asList(nums.get(i), nums.get(j)));
                }
            }
        }
        return list.size();
    }
}