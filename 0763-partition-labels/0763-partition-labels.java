// class Solution {
//     public List<Integer> partitionLabels(String s) {
//         Map<Character,Integer> map = new HashMap<>();
//         List<Integer> list = new ArrayList<>();
//         for(int i=0;i<s.length();i++){
//             map.put(s.charAt(i),i);
//         }
//         int st=0;
//         int e=0;
//         for(int i=0;i<s.length();i++){
//             e = Math.max(e,map.get(s.charAt(i)));
//             if(i==e){
//                 list.add(e-st+1);
//                 st=i+1;
//             }
//         }
//         return list;
//     }
// }
class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        HashSet<Character> set = new HashSet<>();
        List<Integer> ans = new ArrayList<>();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int start = 0;

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            set.add(ch);
            map.put(ch, map.get(ch) - 1);

            if(map.get(ch) == 0){
                set.remove(ch);
            }

            if(set.isEmpty()){
                ans.add(i - start + 1);
                start = i + 1;
            }
        }

        return ans;
    }
}