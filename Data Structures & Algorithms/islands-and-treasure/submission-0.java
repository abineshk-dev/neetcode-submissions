class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean[][] visited=new boolean[m][n];
        Queue<int[]> q=new LinkedList<>();
        int[][] direction={{1,0},{-1,0},{0,1},{0,-1}};
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    visited[i][j]=true;
                    q.offer(new int[]{i,j});
                }
            }
        }
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                int[] cur=q.poll();
                int x=cur[0];
                int y=cur[1];
                for(int[] dir : direction){
                    int nx=x+dir[0];
                    int ny=y+dir[1];
                    if(nx>=0 && ny>=0 && nx<m && ny<n && !visited[nx][ny]
                    && grid[nx][ny]!=-1){
                        visited[nx][ny]=true;
                        grid[nx][ny]=0;
                        grid[nx][ny]=grid[x][y]+1;
                        q.offer(new int[]{nx,ny});
                       // grid[nx][ny]=grid[x][y]+1;
                    }
                }
            }
        }
    }
}
