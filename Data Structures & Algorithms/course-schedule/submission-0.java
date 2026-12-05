class Solution {
    List<List<Integer>> adj;
    int[] state;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        adj=new ArrayList<>();
        state=new int[numCourses];
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edges : prerequisites){
            int e=edges[0];
            int v=edges[1];
            adj.get(e).add(v);
        }
        for(int i=0;i<numCourses;i++){
            if(dfs(i,-1,state)) return false;
        }
        return true;
    }
    boolean dfs(int node,int parent,int[] state){
        state[node]=1;
        for(int nei : adj.get(node)){
            if(state[nei]==0){
                if(dfs(nei,node,state)) return true;
            }
            else if(state[nei]==1) return true;
        }
        state[node]=2;
        return false;
    }
}
