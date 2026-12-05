class Solution {
    List<List<Integer>> res = new ArrayList<>();
    int[] nums;
    int target;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        this.nums = nums;
        this.target = target;
        dfs(0 , 0 , new ArrayList<>());
        return res;
    }
    void dfs(int index , int t , List<Integer> list){
        if(t == target){
            res.add(new ArrayList<>(list));
            return;
        }
        if(t > target) return;
        for(int i = index ; i < nums.length ; i++){
            list.add(nums[i]);
            dfs(i , nums[i] + t, list);
            list.remove(list.size() - 1);
        }
    }
}
