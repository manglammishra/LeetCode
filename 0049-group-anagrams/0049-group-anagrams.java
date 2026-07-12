// class Solution {
//     public List<List<String>> groupAnagrams(String[] strs) {
//         HashMap<String, List<String>> map = new HashMap<>();
//         for(String word: strs){
//             int[] cnt = new int[26];
//             for(char ch:word.toCharArray()){
//                 cnt[ch-'a']++;
//             }
//             StringBuilder sb = new StringBuilder();
//             for(int i= 0;i<26;i++){
//                 sb.append('#').append(cnt[i]);
//             }
//             String key = sb.toString();
//             map.putIfAbsent(key,new ArrayList<>());
//             map.get(key).add(word);
//         }
//         return new ArrayList<>(map.values());
//     }
// }
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String word : strs) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(word);
        }
        return new ArrayList<>(map.values());
    }
}
