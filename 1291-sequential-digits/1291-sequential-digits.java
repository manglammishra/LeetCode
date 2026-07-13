class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> ans = new ArrayList<>();
        String source = "123456789";
        for(int i=2;i<=9;i++){
            for(int j=0;j+i<=9;j++){
                String sub = source.substring(j,j+i);
                int num = Integer.parseInt(sub);
                if (num >= low && num <= high) ans.add(num);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}