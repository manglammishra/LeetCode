// class Solution {
//     public int totalNumbers(int[] digits) {
//         boolean[] used = new boolean[digits.length];
//         HashSet<Integer> set = new HashSet<>();
//         return solve(0,digits,used,set);
//     }
//     public int solve(int i,int[] digits,boolean[] used ,HashSet<Integer> set){
//         int cnt=0;
//         if(i==3) return 1;
//         for(int j=0;j<digits.length;j++){
//             int digit=digits[j];
//             if(used[j]) continue;
//         if(set.contains(digit)) continue;
//         if(i==0 && digit==0) continue;
//         if(i==2 && digit%2!=0) continue;
//         used[j]=true;
//         set.add(digit);
//         cnt += solve(i+1,digits,used,set);
//         used[j]=false;
//         set.remove(digit);
//         }
//         return cnt;
//     }
// }
class Solution {
    public int totalNumbers(int[] digits) {
        boolean[] used = new boolean[digits.length];
        HashSet<Integer> uniqueNumbers = new HashSet<>();
        solve(0, 0, digits, used, uniqueNumbers);
        return uniqueNumbers.size();
    }

    private void solve(int count, int currentVal, int[] digits, boolean[] used, HashSet<Integer> uniqueNumbers) {
        if (count == 3) {
            uniqueNumbers.add(currentVal);
            return;
        }

        for (int j = 0; j < digits.length; j++) {
            if (used[j]) continue;
            
            int digit = digits[j];
            if (count == 0 && digit == 0) continue;          // No leading zero
            if (count == 2 && digit % 2 != 0) continue;     // Must be even

            used[j] = true;
            solve(count + 1, currentVal * 10 + digit, digits, used, uniqueNumbers);
            used[j] = false;
        }
    }
}