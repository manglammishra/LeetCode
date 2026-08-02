class Solution {
    public int minOperations(List<Integer> nums, int k) {
        HashSet<Integer> set = new HashSet<>();
        int cnt=0;
        for(int i=nums.size()-1;i>=0;i--){
            int val = nums.get(i);
            cnt++;
            if(val<=k){
                set.add(val);
                if(set.size()==k) return cnt;
            }
        }
        return cnt;
    }
}