class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>> list = new ArrayList<>();
        solve(0,arr,list,new ArrayList<>(),0,target);
        return list;
    }
    public void solve(int i, int[] arr, List<List<Integer>> list,List<Integer> list2,int sum,int target){
        if(sum==target){
            list.add(new ArrayList<>(list2));
            return;
        }
        if (i==arr.length || sum>target) return;
        list2.add(arr[i]);
        solve(i,arr,list,list2,sum+arr[i],target);
        list2.remove(list2.size()-1);
        solve(i+1,arr,list,list2,sum,target);
    }
}