class Solution {
    public int longestPalindrome(String s) {
        int[] freq = new int[128];
        for(char c :s.toCharArray()) freq[c]++;
        int length=0;
        boolean isOdd= false;
        for(int cnt:freq){
            length += (cnt/2)*2;
            if(cnt%2==1) isOdd = true;
        }
        if(isOdd) length++;
        return length;
    }
}