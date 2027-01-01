class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        int[] freq= new int[26];
        int max=0;
        for(char ch: s.toCharArray()){
            int idx=ch-'a';
            freq[idx]++;
            if(freq[idx]>freq[max]) max=idx;
        }
        if(freq[max]>(n+1)/2) return "";
        char[] res = new char[n];
        int i = 0;
        while(freq[max]>0){
            res[i]=(char)('a'+max);
            i+=2;
            freq[max]--;
        }
        for(int j=0;j<26;j++){
            while(freq[j]>0){
                if(i>=n) i=1;
                res[i]=(char)('a'+j);
                i+=2;
                freq[j]--;
            }
        }
        return new String(res);
    }
}