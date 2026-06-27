class Solution {
    public int findLHS(int[] nums){
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums)
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        int max=0;
        for (int num : freq.keySet()) {
            if (freq.containsKey(num+1))
                max = Math.max(max,freq.get(num)+freq.get(num+1));
        }
        return max;
    }
}