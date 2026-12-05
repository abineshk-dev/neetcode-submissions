class Solution {
    int m,n;
    int[][] height;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        List<List<Integer>> res = new ArrayList<>();
        
        m = heights.length;
        n = heights[0].length;
        this.height = heights;

        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        //top
        for(int i = 0; i < n; i++) dfs(0 ,i ,pacific);
        //bottom
        for(int i = 0; i < n; i++) dfs(m-1 ,i ,atlantic);
        //left
        for(int i = 0; i < m; i++) dfs(i ,0 ,pacific);
        //right
        for(int i = 0; i < m; i++) dfs(i ,n-1 ,atlantic);

        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n; j++){
                if(pacific[i][j] && atlantic[i][j]){
                    res.add(Arrays.asList(i,j)); 
                }
            }
        }
        return res;
    }
    void dfs(int i, int j, boolean[][] grid){
        if(grid[i][j]) return;
        grid[i][j] = true;

        if(i+1 < m && !grid[i+1][j] && height[i+1][j] >= height[i][j]) dfs(i+1,j,grid);
        if(j+1 < n && !grid[i][j+1] && height[i][j+1] >= height[i][j]) dfs(i,j+1,grid);
        if(i-1 >= 0 && !grid[i-1][j] && height[i-1][j] >= height[i][j]) dfs(i-1,j,grid);
        if(j-1 >= 0 && !grid[i][j-1] && height[i][j-1] >= height[i][j]) dfs(i,j-1,grid);
    }
}
