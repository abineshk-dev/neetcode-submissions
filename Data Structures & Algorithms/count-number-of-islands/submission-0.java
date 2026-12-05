class Solution {
    boolean[][] visited;
    int m;
    int n;
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        this.m=m;
        this.n=n;
        visited=new boolean[m][n];
        int island=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(visited[i][j]!=true && grid[i][j]=='1'){
                        dfs(i,j,grid,visited);
                        island++;
                }
            }
        }
        return island;
    }
    void dfs(int i,int j,char[][] grid,boolean[][] visited){
        if(i<0 || j<0 || i>=m || j>=n ) return;
        if(visited[i][j] || grid[i][j]=='0') return;
        visited[i][j]=true;
        dfs(i+1,j,grid,visited);
        dfs(i-1,j,grid,visited);
        dfs(i,j+1,grid,visited);
        dfs(i,j-1,grid,visited);
    }
}
