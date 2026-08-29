class Solution {
    public List<List<Integer>> subsetsWithDup(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> result = new ArrayList<>();
        choose(0, arr, new ArrayList<>(), result);
        return result;
    }
    public static void choose(int i, int[] arr, List<Integer> curr, List<List<Integer>> res){
        if(i == arr.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        curr.add(arr[i]);
        choose(i+1,arr, curr, res);
        curr.remove(curr.size() - 1);
        while(i+1 <arr.length && arr[i] == arr[i+1]) i++;
        choose(i+1,arr, curr, res);
    }
}