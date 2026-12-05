class Solution {
    List<List<Integer>> adj;
    int[] states;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        adj = new ArrayList<>();
        states = new int[numCourses];

        for(int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] node : prerequisites){
            int u = node[0];
            int v = node[1];

            adj.get(v).add(u);
        }

        for(int i = 0; i < numCourses; i++){
            if(states[i] == 0){
                if(dfs(i)) return false;
            }
        }
        return true;
    }

    boolean dfs(int node){
        states[node] = 1;

        for(int nei : adj.get(node)){
            if(states[nei] == 0){
                if(dfs(nei)) return true;
            }
            else if(states[nei] == 1){
                return true;
            }
        }

        states[node] = 2;
        return false;
    }
}
