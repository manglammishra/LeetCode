class Solution {
    public int findPairs(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int ele: nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        int cnt=0;
        for(int num : map.keySet()){
            if (k == 0) {
                if(map.get(num)>1) cnt++;
        }
        else{
            if(map.containsKey(num+k)) cnt++;
        }
        }
        return cnt;
    }
}