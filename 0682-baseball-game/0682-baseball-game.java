class Solution {
    public int calPoints(String[] s) {
        Stack<Integer> st = new Stack<>();
        for(String ch: s){
            if(ch.equals("C")) st.pop();
            else if(ch.equals("D")) st.push(2*st.peek());
            else if(ch.equals("+")){
                int top = st.pop();
                int val = top+ st.peek();
                st.push(top);
                st.push(val);
            }
            else{
                st.push(Integer.parseInt(ch));
            }
    }
    int sum=0;
    for(int score:st) sum+=score;
    return sum;
}
}