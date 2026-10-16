class Solution {
    public List<List<Integer>> combinationSum2(int[] arr, int target) {
        Arrays.sort(arr);
        List<List<Integer>> list = new ArrayList<>();
        solve(0,arr,list,new ArrayList<>(),target);
        return list;
    }
        public void solve(int st, int[] arr, List<List<Integer>> list,List<Integer> list2,int target){
        if(target==0){
            list.add(new ArrayList<>(list2));
            return;
        }
        for(int i=st;i<arr.length;i++){
        if (i>st && arr[i]==arr[i-1]) continue;
        if (arr[i]>target) break;
        list2.add(arr[i]);
        solve(i+1,arr,list,list2,target-arr[i]);
        list2.remove(list2.size()-1);
        }
    }
}