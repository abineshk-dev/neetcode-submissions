class Solution {
    List<List<Integer>> adj;
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n-1) return false;
        int component=0;
        adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e : edges){
            int u=e[0];
            int v=e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited=new boolean[n];
        if(dfs(0,-1,visited)) return false;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
    boolean dfs(int node,int parent,boolean[] visited){
        visited[node]=true;
        for(int nei : adj.get(node)){
            if(!visited[nei]){
                if(dfs(nei,node,visited)) return true;
            }
            else if (nei!=parent) return true;
        }
        return false;
    }
}
