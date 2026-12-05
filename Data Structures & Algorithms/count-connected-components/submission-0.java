class Solution {
    boolean[] visited;
    List<List<Integer>> adj;
    public int countComponents(int n, int[][] edges) {
        visited = new boolean[n];
        adj = new ArrayList<>();
        int connected = 0;
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                dfs(i);
                connected++;
            }
        }
        return connected;
    }
    void dfs(int node){
        visited[node] = true;
        for(int nei : adj.get(node)){
            if(!visited[nei]){
                dfs(nei);
            }
        }
    }
}
