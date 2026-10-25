class Solution {
    public int convert(String s){
        int m = ((s.charAt(0)-'0')*10 + (s.charAt(1)-'0'));
        int d = ((s.charAt(3)-'0')*10 + (s.charAt(4)-'0'));
        int ans=0;
        int[] days ={
        31, 28, 31, 30, 31, 30,
        31, 31, 30, 31, 30, 31
    };
    for(int i=0;i<m-1;i++){
        ans+=days[i];
    }
    return ans + d;
    }
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int d1 = convert(arriveAlice);
        int d2 = convert(leaveAlice);
        int d3 = convert(arriveBob);
        int d4 = convert(leaveBob);
        return Math.max(0,Math.min(d2,d4)-Math.max(d1,d3)+1);
    }
}