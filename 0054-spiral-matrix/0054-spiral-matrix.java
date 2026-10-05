class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        List<Integer> list = new ArrayList<>();
        int top = 0;
        int bott=m-1;
        int left=0;
        int right=n-1;
        while(top<=bott && left<=right){
            for(int i=left;i<=right;i++){
                list.add(matrix[top][i]);
            }
            top++;
            for(int i=top;i<=bott;i++){
                list.add(matrix[i][right]);
            }
            right--;
            if(top<=bott){
            for(int i=right;i>=left;i--){
                list.add(matrix[bott][i]);
            }
            bott--;
            }
            if(left<=right){
            for(int i=bott;i>=top;i--){
                list.add(matrix[i][left]);
            }
            left++;
            }
        }
        return list;
    }
}