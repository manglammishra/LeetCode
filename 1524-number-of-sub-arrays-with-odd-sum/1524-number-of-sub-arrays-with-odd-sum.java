class Solution {
    public int numOfSubarrays(int[] arr) {
        int n= arr.length;
        int mod=1000000007;
        int even=1;
        int odd=0;
        int sum=0;
        int cnt=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum%2!=0){
                cnt=(cnt+even)%mod;
                odd++;
            }
            else{
                cnt=(cnt+odd)%mod;
                even++;
            }
        }
        return cnt;
    }
}