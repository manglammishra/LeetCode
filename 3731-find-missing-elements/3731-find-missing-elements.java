class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        int max = nums[0];
        int min = nums[0];
        for(int num:nums){
            set.add(num);
            max = Math.max(max,num);
            min = Math.min(min,num);
        }
        for(int i=min+1;i<max;i++){
            if(!set.contains(i)) list.add(i);
        }
        return list;
    }
}