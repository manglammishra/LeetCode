class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int start=0; // starting index
        int max=1; // max 1 hi mila abhi tk
        int[][] dp = new int[n][n];
        for(int k=0;k<n;k++){
            int i=0,j=k;
            while(j<n){
                if(i==j) dp[i][j]=1;
                else if(j==i+1){
                    if(s.charAt(i)==s.charAt(j)) dp[i][j]=1;
                }
                else{
                    if(s.charAt(i)==s.charAt(j)){
                        if(dp[i+1][j-1]==1) dp[i][j]=1;
                    }
                }
                if(dp[i][j]==1 && (j-i+1)>max){
                    start = i;
                    max = j-i+1; //update 
                }
                i++;
                j++;
            }
        }
        return s.substring(start,start+max);
    }
}