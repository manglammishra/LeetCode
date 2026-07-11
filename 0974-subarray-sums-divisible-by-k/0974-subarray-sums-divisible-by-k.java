class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0;
        int cnt = 0;
        for (int i = 0;i<nums.length;i++){
            sum += nums[i];
            int rem=((sum % k)+ k)%k; // negative ke liye bhi
            if (map.containsKey(rem)) {
                cnt+=map.get(rem);
            }
            map.put(rem, map.getOrDefault(rem,0) + 1);
        }
        return cnt;
    }
}
