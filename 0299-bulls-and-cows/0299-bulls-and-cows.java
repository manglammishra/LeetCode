class Solution {
    public String getHint(String secret, String guess) {
        int bull=0;
        int cow=0;
        int[] s = new int[10];
        int[] g = new int[10];
        for(int i=0;i<secret.length();i++){
            char a = secret.charAt(i);
            char b = guess.charAt(i);
            if(a==b) bull++;
            else{
                s[a-'0']++;
                g[b-'0']++;
            }
        }
        for(int i=0;i<10;i++){
            cow+=Math.min(s[i],g[i]);
        }
        return bull+"A"+cow+"B";
    }
}