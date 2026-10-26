class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int left=0;
        int right=tokens.length - 1;
        int cnt=0;
        int max=0;
        while (left<=right) {
            if (power>=tokens[left]){
                power -= tokens[left];
                cnt++;
                left++;
                max = Math.max(max,cnt);
            }
            else if(cnt>0){
                power += tokens[right];
                cnt--;
                right--;
            }
            else break;
        }
       return max;
    }
}