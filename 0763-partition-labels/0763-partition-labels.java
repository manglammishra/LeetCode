class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),i);
        }
        int st=0;
        int e=0;
        for(int i=0;i<s.length();i++){
            e = Math.max(e,map.get(s.charAt(i)));
            if(i==e){
                list.add(e-st+1);
                st=i+1;
            }
        }
        return list;
    }
}