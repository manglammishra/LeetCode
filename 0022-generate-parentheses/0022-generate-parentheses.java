class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        backtrack("",0,0,n,ans);
        return ans;
    }
    public void backtrack(String curr, int op, int cl,int n,List<String> ans){
        if(curr.length()==2*n){
            ans.add(curr);
            return;
        }
        if(op<n) backtrack(curr+"(",op+1,cl,n,ans);
        if(cl<op) backtrack(curr+")",op,cl+1,n,ans);
    }
}