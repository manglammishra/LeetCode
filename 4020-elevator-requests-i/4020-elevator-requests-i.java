class Solution {
    public int elevatorRequests(int n, int[] arr) {
        int curr =0;
        int tt = 0;
        for(int i=0;i<arr.length;i++){
            tt += Math.abs(curr-arr[i]);
            curr = arr[i];
        }
        return tt;
    }
}