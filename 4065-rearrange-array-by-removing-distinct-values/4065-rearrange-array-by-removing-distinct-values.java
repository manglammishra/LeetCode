// class Solution {
//     public int[] rearrangeArray(int[] nums) {
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int num:nums){
//             map.put(num,map.getOrDefault(num,0)+1);
//         }
//         ArrayList<Integer> list = new ArrayList<>();
//         while(!map.isEmpty()){
//             ArrayList<Integer> key = new ArrayList<>(map.keySet());
//             for(int num:key){
//                 list.add(num);
//                 int freq = map.get(num);
//                 if(freq==1) map.remove(num);
//                 else map.put(num,freq-1);
//             }
//         }
//         int[] res = new int[list.size()];
//         for (int i=0; i<list.size();i++) {
//             res[i] = list.get(i);
//         }
//         return res;
//     }
// }
class Solution {
    public int[] rearrangeArray(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        ArrayList<Integer> list = new ArrayList<>();

        while (!map.isEmpty()) {

            ArrayList<Integer> key = new ArrayList<>(map.keySet());
            Collections.sort(key);

            for (int num : key) {

                list.add(num);

                int freq = map.get(num);

                if (freq == 1) {
                    map.remove(num);
                } else {
                    map.put(num, freq - 1);
                }
            }
        }

        int[] res = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }

        return res;
    }
}