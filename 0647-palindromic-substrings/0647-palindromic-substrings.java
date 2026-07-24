class Solution {
    public int countSubstrings(String s){
        int n = s.length();
        int cnt=0;
        int[][] dp = new int[n][n];
        for(int k=0;k<n;k++){
            int i=0,j=k;
            while(j<n){
                if(i==j){
                    dp[i][j]=1;
                    cnt++;
                }
                else if(j==i+1){
                    if(s.charAt(i)==s.charAt(j)){
                        dp[i][j]=1;
                        cnt++;
                    }
                }
                else{
                    if(s.charAt(i)==s.charAt(j)){
                        if(dp[i+1][j-1]==1){
                            dp[i][j]=1;
                            cnt++;
                        }
                    }
                }
                i++;
                j++;
            }
        }
        return cnt;
    }
    // public int countSubstrings(String s) {
    //     int cnt=0;
    //     for(int i=0;i<s.length();i++){
    //         for(int j=i;j<s.length();j++){
    //             String sub = s.substring(i,j+1);
    //             if(isPalindrome(sub)) cnt++;
    //         }
    //     }
    //     return cnt;
    // }
    // public boolean isPalindrome(String s){
    //     int n = s.length();
    //     int i=0;
    //     int j=n-1;
    //     while(i<j){
    //         if(s.charAt(i) != s.charAt(j)) return false;
    //         i++;
    //         j--;
    //     }
    //     return true;
    // }
}