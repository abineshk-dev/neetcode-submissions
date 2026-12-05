class Solution {
    List<List<Integer>> res = new ArrayList<>();
    int[] nums;
    int target;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        this.nums = candidates;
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
            if(i > index && nums[i] == nums[i-1]) continue;
            list.add(nums[i]);
            dfs(i+1, nums[i] + t, list);
            list.remove(list.size() - 1);
        }
    }
}
