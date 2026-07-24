class Solution {
    public int strStr(String a, String b) {
        for(int i=0;i<=a.length()-b.length();i++){
            int j=0;
            while(j<b.length() && a.charAt(j+i)==b.charAt(j)) j++;
            if(j==b.length()) return i;
        }
        return -1;
    }
}