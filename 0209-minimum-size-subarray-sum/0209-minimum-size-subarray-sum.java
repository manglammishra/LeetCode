class Solution {
    public int minSubArrayLen(int target, int[] arr) {
        int n=arr.length;
        int min=Integer.MAX_VALUE;
        int j=0;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            while(sum>=target){
                min=Math.min(min,i-j+1);
                sum -= arr[j];
                j++;
            }
        }
        return min==Integer.MAX_VALUE ? 0 : min;
    }
}