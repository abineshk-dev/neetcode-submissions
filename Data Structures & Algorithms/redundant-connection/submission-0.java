class Solution {
    int[] parent;
    int[] rank;
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n+1];
        rank = new int[n+1];
        for(int i = 0; i <= n; i++){
            parent[i] = i;
            rank[i] = 0;
        }
        for(int[] edge : edges){
            int x = edge[0];
            int y = edge[1];

            int px = find(x);
            int py = find(y);

            if(px == py){
                return new int[]{x,y};
            }
            union(px,py);
        }
        return new int[0];
    }
    int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }   
    void union(int px ,int py){
        if(rank[px] > rank[py]){
            parent[py] = px;
        }
        else if(rank[px] < rank[py]){
            parent[px] = py;
        }
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

}
