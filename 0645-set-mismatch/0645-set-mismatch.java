class Solution {
    public int[] findErrorNums(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num: nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int dup = -1;
        int missu = -1;
        for(int i=1;i<=nums.length;i++){
            int cnt = map.getOrDefault(i, 0);
            if(cnt==2) dup =i;
            if(cnt==0) missu =i;
        }
        return new int[]{dup,missu};
    }
}