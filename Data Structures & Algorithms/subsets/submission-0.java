class Solution {
    List<List<Integer>> res=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backTracking(0,nums,new ArrayList<>());
        return res;
    }
    void backTracking(int index,int[] nums,List<Integer> path){
        if(index==nums.length){
            res.add(new ArrayList<>(path));
            return;
        }
        path.add(nums[index]);
        backTracking(index+1,nums,path);
        path.remove(path.size()-1);
        backTracking(index+1,nums,path);
    }
}
