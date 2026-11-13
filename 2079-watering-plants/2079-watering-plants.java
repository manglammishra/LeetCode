class Solution {
    public int wateringPlants(int[] plants, int capacity) {
        int n =plants.length;
        int cap=capacity;
        int cnt=0;
        for(int i=0;i<n;i++){
            if(cap<plants[i]){
                cnt+=2*i+1;
                cap=capacity;
            }
            else cnt++;
            cap-=plants[i];
        }
        return cnt;
    }
}