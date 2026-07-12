class Solution {
    public int similarPairs(String[] words) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int pairs=0;
        for(String word: words){
            int mask=0;
            for(char ch: word.toCharArray()){
                mask |=(1 << (ch-'a'));
            }
            int seen = map.getOrDefault(mask,0);
            pairs += seen;
            map.put(mask,seen+1);
        }
        return pairs;
    }
}