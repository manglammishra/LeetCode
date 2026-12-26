class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        for(char str:s.toCharArray()){
            map.put(str,map.getOrDefault(str,0)+1);
        }
        if(k>=map.size()) return 0;
        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int del = 0;
        for (int i=0;i<list.size()-k;i++) {
            del+=list.get(i);
        }
        return del;
    }
}