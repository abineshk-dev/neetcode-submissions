class Solution {
    int sum=0;
    int m;
    int n;
    public int maxAreaOfIsland(int[][] grid) {
        m=grid.length;
        n=grid[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int cur=dfs(i,j,grid);
                sum=Math.max(cur,sum);
            }
        }
        return sum;
    }
    int dfs(int i,int j,int[][] grid){
        if(i<0 || j<0 || i>=m || j>=n || grid[i][j]==0) return 0;
        grid[i][j]=0;
        int cur=1+dfs(i+1,j,grid)+
                dfs(i-1,j,grid)+
                dfs(i,j+1,grid)+
                dfs(i,j-1,grid);
        return cur;
    }
}
