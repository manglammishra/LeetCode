class Solution {
    public int GCD(int a,int b){
        if(b==0) return a;
        return GCD(b,a%b);
    }
    public int gcdOfOddEvenSums(int n) {
        int sum1=0;
        int sum2=0;
        int i=1;
        while(i<=n){
            sum1  += (2 * i - 1);
            sum2 += (2 * i);
            i++; 
        }
        return GCD(sum1,sum2);
    }
}