class Solution {
    public int countTestedDevices(int[] batt) {
        int cnt = 0;
        int d = 0;
        for (int i=0;i<batt.length; i++) {
            int curr= batt[i] - d;
            if (curr > 0) {
                cnt++;
                d++;
            }
        }
        return cnt;
    }
}