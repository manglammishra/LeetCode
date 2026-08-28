class Solution {
    // public List<List<Integer>> subsets(int[] arr) {
    //     int n=arr.length;
    //     int m=(1<<n);
    //     List<List<Integer>> ans=new ArrayList<>();
    //     for(int i=0;i<m;i++){
    //         List<Integer> a=new ArrayList<>();
    //         for(int j=0;j<n;j++){
    //             if((i>>j)%2==1) a.add(arr[j]);
    //         }
    //         ans.add(a);
    //     }
    //     return ans;
    public List<List<Integer>> subsets(int[] arr){
        List<List<Integer>> result = new ArrayList<>();
        choose(0, arr, new ArrayList<>(), result);
        return result;
    }
    public static void choose(int i, int[] arr, List<Integer> curr, List<List<Integer>> res){
        if(i == arr.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        choose(i+1,arr, curr, res);
        curr.add(arr[i]);
        choose(i+1,arr, curr, res);
        curr.remove(curr.size() - 1);
    }
}