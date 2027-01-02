class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashMap<String,Integer> map = new HashMap<>();
        String[] a = s1.split(" ");
        String[] b = s2.split(" ");
        for(String w1: a){
            map.put(w1,map.getOrDefault(w1,0)+1);
        }
        for(String w2: b){
            map.put(w2,map.getOrDefault(w2,0)+1);
        }
        ArrayList<String> ans = new ArrayList<>();
        for(String word:map.keySet()){
            if(map.get(word)==1) ans.add(word);
        }
        return ans.toArray(new String[0]);
    }
}