class Solution {
    public int numJewelsInStones(String j, String s) {
        HashSet<Character> set = new HashSet<>();
        for(char ch : j.toCharArray()){
            set.add(ch);
        }
        int cnt=0;
        for(char ch : s.toCharArray()){
            if(set.contains(ch)) cnt++;
        }
        return cnt;
    }
}