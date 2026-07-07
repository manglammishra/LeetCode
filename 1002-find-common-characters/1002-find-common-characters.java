class Solution {
    public List<String> commonChars(String[] words) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch: words[0].toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int i=1;i<words.length;i++){
            HashMap<Character,Integer> map2 = new HashMap<>();
            for(char ch: words[i].toCharArray()){
                map2.put(ch,map2.getOrDefault(ch,0)+1);
            }
            HashMap<Character,Integer> map3 = new HashMap<>();
            for(char ch: map.keySet()){
                if(map2.containsKey(ch)){
                    map3.put(ch,Math.min(map.get(ch) , map2.get(ch)));
                }
            }
            map=map3;
        }
        List<String> list= new ArrayList<>();
        for (Map.Entry<Character,Integer> entry:map.entrySet()){
            for (int i = 0; i < entry.getValue(); i++) {
                list.add(String.valueOf(entry.getKey()));
            }
        }
        return list;
    }
}
