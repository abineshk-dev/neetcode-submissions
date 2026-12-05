class Solution {
    Set<List<Integer>> res = new HashSet<>();
    int[] nums;
    int n;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        this.nums = nums;
        n = nums.length;
        Arrays.sort(nums);
        dfs(0 , new ArrayList<>());
        return new ArrayList<>(res);
    }
    void dfs(int index , List<Integer> list){
        if(index == n){
            res.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[index]);
        dfs(index+1 , list);
        list.remove(list.size() - 1);
        dfs(index+1 , list);
    }
}
