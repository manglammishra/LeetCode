/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int mat[][] = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(mat[i],-1);
        }
        int leftcol = 0, rightcol= n-1, topRow=0,bottomRow=m-1;
        while(head!=null){
            for(int i=leftcol;i<=rightcol;i++){
                if(head==null) break;
                mat[topRow][i] = head.val;
                head=head.next;
            }
            topRow++;

            for(int i=topRow;i<=bottomRow;i++){
                if(head==null) break;
                mat[i][rightcol] = head.val;
                head=head.next;
            }
            rightcol--;

            for(int i=rightcol;i>=leftcol;i--){
                if(head==null) break;
                mat[bottomRow][i] = head.val;
                head=head.next;
            }
            bottomRow--;

            for(int i=bottomRow;i>=topRow;i--){
                if(head==null) break;
                mat[i][leftcol] = head.val;
                head=head.next;
            }
            leftcol++;
        }
        return mat;
    }
}