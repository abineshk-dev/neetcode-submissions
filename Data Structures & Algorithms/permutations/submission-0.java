class Solution {
    List<List<Integer>> res=new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        boolean[] visited=new boolean[nums.length];
        bt(nums,visited,new ArrayList<>());
        return res;
    }
    void bt(int[] nums,boolean[] visited,List<Integer> path){
        if(path.size()==nums.length){
            res.add(new ArrayList<>(path));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(visited[i])continue;
            visited[i]=true;
            path.add(nums[i]);
            bt(nums,visited,path);
            path.remove(path.size()-1);
            visited[i]=false;
        }
    }
}
